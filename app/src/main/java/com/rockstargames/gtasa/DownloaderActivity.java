/**
 * Modified for Offline Launch by MichaelAnthonyCajayon
 */
package com.rockstargames.gtasa;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public final class DownloaderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("packNames", new String[]{
                "data_main", "data_sfx1", "data_sfx2", "data_streams"
        });
        intent.putExtra("packPaths", new String[]{
                null, null, null, null
        });
        startActivity(intent);
        finish();
    }
}
