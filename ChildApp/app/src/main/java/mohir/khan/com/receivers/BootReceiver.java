package mohir.khan.com.receivers;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import mohir.khan.com.services.FirebaseCommandService;
public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context ctx, Intent i) {
        ContextCompat.startForegroundService(ctx, new Intent(ctx, FirebaseCommandService.class));
    }
}
