package com.my.newproject21;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class DebugActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            String error = intent.getStringExtra("error");

            if (error != null) {
                AlertDialog dialog = new AlertDialog.Builder(this)
                        .setTitle("An error occurred")
                        .setMessage(error)
                        .setPositiveButton("End Application", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog1, int which) {
                                finish();
                            }
                        })
                        .create();

                TextView messageView = dialog.findViewById(android.R.id.message);
                if (messageView != null) {
                    messageView.setTextIsSelectable(true);
                }

                dialog.show();
            }
        }
    }
}
