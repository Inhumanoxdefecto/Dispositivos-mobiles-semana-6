package cl.aiep.semana6;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import cl.aiep.semana6.model.Ubicacion;

public class MenuActivity extends AppCompatActivity {

    private static final int REQ_LOC = 1001;
    private FusedLocationProviderClient fusedLocationClient;
    private TextView statusTxt;
    private Button saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        statusTxt = findViewById(R.id.statusTxt);
        saveBtn = findViewById(R.id.saveBtn);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestAndSave();
            }
        });
    }

    private void requestAndSave() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQ_LOC);
        } else {
            getAndSave();
        }
    }

    private void getAndSave() {
        fusedLocationClient.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    double lat = location.getLatitude();
                    double lon = location.getLongitude();
                    String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
                    DatabaseReference ref = FirebaseDatabase.getInstance().getReference("ubicaciones").child(uid);
                    String id = ref.push().getKey();
                    Ubicacion u = new Ubicacion(lat, lon, System.currentTimeMillis(), uid);
                    ref.child(id).setValue(u);
                    statusTxt.setText("Guardado: lat=" + lat + " lon=" + lon);
                    Toast.makeText(MenuActivity.this, "Ubicación guardada", Toast.LENGTH_SHORT).show();
                } else {
                    statusTxt.setText("Sin última ubicación. Mueve el dispositivo o abre Google Maps y reintenta.");
                }
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_LOC && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getAndSave();
        } else {
            Toast.makeText(this, "Permiso de ubicación requerido", Toast.LENGTH_SHORT).show();
        }
    }
}
