package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import androidx.work.Worker;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class lde implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ lde(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rde rdeVarC;
        long jNanoTime;
        switch (this.a) {
            case 0:
                ((wde) this.b).a.trySetResult(null);
                return;
            case 1:
                break;
            case 2:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.b).c.y0;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 3:
                ((Toolbar) this.b).w();
                return;
            case 4:
                wle wleVar = (wle) this.b;
                Window.Callback callback = wleVar.g;
                Menu menuG0 = wleVar.g0();
                pl8 pl8Var = menuG0 instanceof pl8 ? (pl8) menuG0 : null;
                if (pl8Var != null) {
                    pl8Var.w();
                }
                try {
                    menuG0.clear();
                    if (!callback.onCreatePanelMenu(0, menuG0) || !callback.onPreparePanel(0, null, menuG0)) {
                        menuG0.clear();
                    }
                    if (pl8Var != null) {
                        pl8Var.v();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (pl8Var != null) {
                        pl8Var.v();
                    }
                    throw th;
                }
            case 5:
                ((ur3) this.b).q();
                return;
            case 6:
                kte kteVar = (kte) this.b;
                if (kteVar.B0) {
                    kteVar.invalidateSelf();
                    kteVar.scheduleSelf(kteVar.A0, SystemClock.uptimeMillis() + 8);
                    return;
                }
                return;
            case 7:
                ((iaf) this.b).m(0);
                return;
            case 8:
                ViewPager viewPager = (ViewPager) this.b;
                viewPager.setScrollState(0);
                viewPager.q();
                return;
            case 9:
                Worker worker = (Worker) this.b;
                try {
                    worker.a.j(worker.b());
                    return;
                } catch (Throwable th2) {
                    worker.a.k(th2);
                    return;
                }
            case 10:
                gx0 gx0Var = (gx0) this.b;
                gx0Var.Z0.log("OKRTCCall", "💀 pc.timeout");
                fe6 fe6Var = fe6.a;
                gx0Var.d(fe6Var);
                gx0Var.U0 = fe6Var;
                gx0Var.o2.J(ConversationEndReason.PeerConnectionTimeout.INSTANCE);
                gx0Var.k(g41.c, null);
                return;
            case 11:
                j8e j8eVar = (j8e) this.b;
                try {
                    ((jl7) j8eVar.o).g.execute(new pfe(21, this));
                    return;
                } catch (Throwable th3) {
                    ((jl7) j8eVar.o).n.logException("OKRTCLmsAdapter", "Unexpected executor usage error", th3);
                    return;
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((dzf) this.b).e();
                return;
            case 13:
                ok okVar = ((dzf) ((vbe) this.b).a).d;
                okVar.b(okVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((rzf) this.b).j.i(new nd3(4));
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                throw null;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                jef jefVar = (jef) this.b;
                synchronized (jefVar.a) {
                    try {
                        if (jefVar.b()) {
                            String.valueOf(jefVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **");
                            jefVar.d();
                            if (jefVar.b()) {
                                jefVar.c = 1;
                                jefVar.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case LangUtils.HASH_SEED /* 17 */:
                ((vde) this.b).c(new IOException("TIMEOUT"));
                return;
            case 18:
                synchronized (((z3g) this.b).c) {
                    try {
                        gx9 gx9Var = (gx9) ((z3g) this.b).o;
                        if (gx9Var != null) {
                            gx9Var.d();
                        }
                    } finally {
                    }
                }
                return;
            default:
                w4g w4gVar = (w4g) this.b;
                long j = w4g.y((Context) w4gVar.b).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (j2 == -1 || System.currentTimeMillis() <= j2) {
                    return;
                }
                Context context = (Context) w4gVar.b;
                if (!w4g.y(context).edit().remove("app_set_id").commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    if (strValueOf.length() != 0) {
                        "Failed to clear app set ID generated for App ".concat(strValueOf);
                    }
                }
                if (context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                    return;
                }
                String strValueOf2 = String.valueOf(context.getPackageName());
                if (strValueOf2.length() != 0) {
                    "Failed to clear app set ID last used time for App ".concat(strValueOf2);
                    return;
                }
                return;
        }
        while (true) {
            synchronized (((kee) this.b)) {
                rdeVarC = ((kee) this.b).c();
            }
            if (rdeVarC == null) {
                return;
            }
            hee heeVar = rdeVarC.a;
            boolean zIsLoggable = kee.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                heeVar.e.g.getClass();
                jNanoTime = System.nanoTime();
                xie.d(rdeVarC, heeVar, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                kee.a((kee) this.b, rdeVarC);
                if (zIsLoggable) {
                    heeVar.e.g.getClass();
                    xie.d(rdeVarC, heeVar, "finished run in ".concat(xie.q(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th4) {
                try {
                    ((ThreadPoolExecutor) ((kee) this.b).g.b).execute(this);
                    throw th4;
                } catch (Throwable th5) {
                    if (zIsLoggable) {
                        heeVar.e.g.getClass();
                        xie.d(rdeVarC, heeVar, "failed a run in ".concat(xie.q(System.nanoTime() - jNanoTime)));
                    }
                    throw th5;
                }
            }
        }
    }

    public lde(zyf zyfVar, og0 og0Var) {
        this.a = 15;
        this.b = og0Var;
    }
}
