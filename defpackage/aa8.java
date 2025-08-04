package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.util.SparseArray;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class aa8 extends mb8 {
    public final String f;
    public final MediaRouter2.RoutingController g;
    public final Messenger h;
    public final Messenger i;
    public final Handler k;
    public ta8 o;
    public final /* synthetic */ ea8 p;
    public final SparseArray j = new SparseArray();
    public final AtomicInteger l = new AtomicInteger(1);
    public final eq6 m = new eq6(9, this);
    public int n = -1;

    public aa8(ea8 ea8Var, MediaRouter2.RoutingController routingController, String str) {
        Bundle controlHints;
        this.p = ea8Var;
        this.g = routingController;
        this.f = str;
        Messenger messenger = (routingController == null || (controlHints = routingController.getControlHints()) == null) ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
        this.h = messenger;
        this.i = messenger != null ? new Messenger(new fx(this)) : null;
        this.k = new Handler(Looper.getMainLooper());
    }

    @Override // defpackage.nb8
    public final void d() {
        this.g.release();
    }

    @Override // defpackage.nb8
    public final void f(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        routingController.setVolume(i);
        this.n = i;
        Handler handler = this.k;
        eq6 eq6Var = this.m;
        handler.removeCallbacks(eq6Var);
        handler.postDelayed(eq6Var, 1000L);
    }

    @Override // defpackage.nb8
    public final void i(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        int volume = this.n;
        if (volume < 0) {
            volume = routingController.getVolume();
        }
        int iMax = Math.max(0, Math.min(volume + i, this.g.getVolumeMax()));
        this.n = iMax;
        this.g.setVolume(iMax);
        Handler handler = this.k;
        eq6 eq6Var = this.m;
        handler.removeCallbacks(eq6Var);
        handler.postDelayed(eq6Var, 1000L);
    }

    @Override // defpackage.mb8
    public final void m(String str) {
        MediaRoute2Info mediaRoute2InfoI;
        if (str == null || str.isEmpty() || (mediaRoute2InfoI = this.p.i(str)) == null) {
            return;
        }
        this.g.selectRoute(mediaRoute2InfoI);
    }

    @Override // defpackage.mb8
    public final void n(String str) {
        MediaRoute2Info mediaRoute2InfoI;
        if (str == null || str.isEmpty() || (mediaRoute2InfoI = this.p.i(str)) == null) {
            return;
        }
        this.g.deselectRoute(mediaRoute2InfoI);
    }

    @Override // defpackage.mb8
    public final void o(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = (String) list.get(0);
        ea8 ea8Var = this.p;
        MediaRoute2Info mediaRoute2InfoI = ea8Var.i(str);
        if (mediaRoute2InfoI == null) {
            return;
        }
        ea8Var.x0.transferTo(mediaRoute2InfoI);
    }
}
