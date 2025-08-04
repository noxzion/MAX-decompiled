package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.mediarouter.app.d;

/* loaded from: classes.dex */
public final class qa8 implements View.OnClickListener {
    public final /* synthetic */ d a;

    public qa8(d dVar) {
        this.a = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        PlaybackStateCompat playbackStateCompat;
        int id = view.getId();
        d dVar = this.a;
        if (id == 16908313 || id == 16908314) {
            if (dVar.x0.g()) {
                i = id == 16908313 ? 2 : 1;
                dVar.Z.getClass();
                yb8.g(i);
            }
            dVar.dismiss();
            return;
        }
        if (id != gob.mr_control_playback_ctrl) {
            if (id == gob.mr_close) {
                dVar.dismiss();
                return;
            }
            return;
        }
        if (dVar.g1 == null || (playbackStateCompat = dVar.i1) == null) {
            return;
        }
        int i2 = 0;
        i = playbackStateCompat.getState() != 3 ? 0 : 1;
        if (i != 0 && (dVar.i1.getActions() & 514) != 0) {
            dVar.g1.getTransportControls().pause();
            i2 = nub.mr_controller_pause;
        } else if (i != 0 && (dVar.i1.getActions() & 1) != 0) {
            dVar.g1.getTransportControls().stop();
            i2 = nub.mr_controller_stop;
        } else if (i == 0 && (dVar.i1.getActions() & 516) != 0) {
            dVar.g1.getTransportControls().play();
            i2 = nub.mr_controller_play;
        }
        AccessibilityManager accessibilityManager = dVar.B1;
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || i2 == 0) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.setPackageName(dVar.y0.getPackageName());
        accessibilityEventObtain.setClassName(qa8.class.getName());
        accessibilityEventObtain.getText().add(dVar.y0.getString(i2));
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }
}
