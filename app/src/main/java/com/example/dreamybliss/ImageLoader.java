package com.example.dreamybliss;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import android.widget.ImageView;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImageLoader {

    private static final ExecutorService executor =
            Executors.newFixedThreadPool(4);

    private static final int MAX_CACHE_SIZE =
            (int) (Runtime.getRuntime().maxMemory() / 1024 / 8);

    private static final LruCache<String, Bitmap> imageCache =
            new LruCache<String, Bitmap>(MAX_CACHE_SIZE) {

                @Override
                protected int sizeOf(String key, Bitmap bitmap) {
                    return bitmap.getByteCount() / 1024;
                }
            };

    public static void load(String imageUrl, ImageView imageView) {

        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            imageView.setTag(null);
            imageView.setImageDrawable(null);
            return;
        }

        imageView.setTag(imageUrl);

        Bitmap cachedBitmap = imageCache.get(imageUrl);

        if (cachedBitmap != null) {
            imageView.setImageBitmap(cachedBitmap);
            return;
        }

        imageView.setImageDrawable(null);

        executor.execute(() -> {

            Bitmap bitmap = downloadImage(imageUrl);

            if (bitmap != null) {
                imageCache.put(imageUrl, bitmap);
            }

            imageView.post(() -> {

                Object currentTag = imageView.getTag();

                if (imageUrl.equals(currentTag) && bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                }
            });
        });
    }

    private static Bitmap downloadImage(String imageUrl) {

        HttpURLConnection connection = null;

        try {
            URL url = new URL(imageUrl);

            connection = (HttpURLConnection) url.openConnection();
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(15000);
            connection.setRequestMethod("GET");
            connection.setDoInput(true);
            connection.connect();

            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {

                try (InputStream inputStream = connection.getInputStream()) {
                    return BitmapFactory.decodeStream(inputStream);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            if (connection != null) {
                connection.disconnect();
            }
        }

        return null;
    }
}
