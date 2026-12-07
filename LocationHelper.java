
package com.example.womensafetyalert;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class LocationHelper {

    public static void openLocation(
            Context context,
            double latitude,
            double longitude) {

        Uri locationUri = Uri.parse(
            "geo:" + latitude + "," + longitude
        );

        Intent intent = new Intent(
            Intent.ACTION_VIEW,
            locationUri
        );

        context.startActivity(intent);
    }
}
