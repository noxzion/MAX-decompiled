package defpackage;

import android.animation.ObjectAnimator;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.rlottie.RLottieDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoTrack;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesListenerProxy;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class eq6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                fq6 fq6Var = (fq6) this.b;
                fq6Var.getClass();
                udd.p("fq6", "Clear fresco. BitmapMemoryCache size: %d bytes", Integer.valueOf(a06.u().f.getSizeInBytes()));
                ArrayList arrayList = new ArrayList();
                List listJ = ((di3) fq6Var.c.getValue()).j(di3.r, di3.t);
                int i2 = 0;
                while (true) {
                    int size = listJ.size();
                    fj0 fj0Var = fj0.c;
                    if (i2 >= size) {
                        List listUnmodifiableList = Collections.unmodifiableList(((t52) fq6Var.b.getValue()).C(t52.K, false, null));
                        while (i < listUnmodifiableList.size()) {
                            String strB = ((i22) listUnmodifiableList.get(i)).b.b(fj0Var, ej0.a);
                            if (!TextUtils.isEmpty(strB)) {
                                arrayList.add(fq6.a(Uri.parse(strB)));
                            }
                            i++;
                        }
                        a06.u().f.m(new e44(fq6Var, 13, arrayList));
                        return;
                    }
                    String strQ = ((tf3) listJ.get(i2)).q(fq6Var.a.a.p(), fj0Var);
                    if (!TextUtils.isEmpty(strQ)) {
                        arrayList.add(fq6.a(Uri.parse(strQ)));
                    }
                    i2++;
                }
            case 1:
                rr3 rr3Var = (InviteByPhoneScreen) this.b;
                rr3Var.getRouter().B(rr3Var);
                return;
            case 2:
                ((VideoFrame.I420Buffer) this.b).release();
                return;
            case 3:
                fb7 fb7Var = (fb7) this.b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fb7Var, "translationY", -8.0f, 8.0f);
                objectAnimatorOfFloat.setDuration(2500L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.addUpdateListener(new c00(10, fb7Var));
                objectAnimatorOfFloat.start();
                return;
            case 4:
                bp7 bp7Var = (bp7) this.b;
                try {
                    ((iz2) bp7Var.C.getValue()).a();
                    return;
                } catch (Throwable th) {
                    udd.s("bp7", "Can't clearCache", th);
                    ((r4a) ((g15) bp7Var.w.getValue())).c(new IllegalStateException("Can't clearCache"), false);
                    return;
                }
            case 5:
                ((n9f) this.b).b.setOnClickListener(null);
                return;
            case 6:
                ((r38) this.b).release();
                return;
            case 7:
                o48 o48Var = (o48) this.b;
                n48 n48Var = o48Var.l;
                if (n48Var != null) {
                    o48Var.d.unbindService(n48Var);
                    o48Var.l = null;
                }
                o48Var.c.c.clear();
                return;
            case 8:
                k77[] k77VarArr = MediaKeyboardWidget.G0;
                ((MediaKeyboardWidget) this.b).l0();
                return;
            case 9:
                ((aa8) this.b).n = -1;
                return;
            case 10:
                ((vb8) this.b).a();
                return;
            case 11:
                synchronized (((vd8) this.b).a) {
                }
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                zs8 zs8Var = (zs8) this.b;
                if (!((zy9) zs8Var.b.getValue()).d()) {
                    udd.s("zs8", "restoreUploads: not authorized", null);
                    return;
                } else {
                    udd.q("zs8", "restoreUploadsFromStorage");
                    ((ft8) zs8Var.a.getValue()).a().a(new bx7(new mod(22, zs8Var), new gvf(20, zs8Var), new f5(12, zs8Var)));
                    return;
                }
            case 13:
                k77[] k77VarArr2 = MessagesListWidget.b1;
                MessagesListWidget messagesListWidget = (MessagesListWidget) this.b;
                if (messagesListWidget.isAttached()) {
                    messagesListWidget.t0().x1.set(false);
                    return;
                }
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                pqe pqeVar = (pqe) ((mod) this.b).b;
                pqeVar.X.i(pqeVar.J0);
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((qa9) this.b).e = false;
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                nb9 nb9Var = (nb9) this.b;
                Handler handler = nb9Var.q;
                eq6 eq6Var = nb9Var.r;
                if (handler != null) {
                    handler.removeCallbacks(eq6Var);
                }
                r38 r38Var = nb9Var.m;
                long jK = r38Var != null ? r38Var.k() : 0L;
                r38 r38Var2 = nb9Var.m;
                long jE0 = r38Var2 != null ? r38Var2.e0() : 0L;
                nb9Var.s.m(null, Long.valueOf(jK));
                nb9Var.u.m(null, Long.valueOf(jE0));
                nb9Var.G.m(null, Float.valueOf(gwf.i((float) (jK / nb9Var.E), 0.0f, 1.0f)));
                Handler handler2 = nb9Var.q;
                if (handler2 != null) {
                    handler2.postDelayed(eq6Var, 17L);
                    return;
                }
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ad9 ad9Var = (ad9) this.b;
                if (ad9Var.p) {
                    return;
                }
                ad9Var.p = true;
                k2e k2eVar = ad9Var.c;
                long j = ad9Var.h;
                LinkedHashMap linkedHashMap = b24.a;
                synchronized (b24.class) {
                }
                Locale locale = Locale.US;
                ExportException exportExceptionD = ExportException.d(new IllegalStateException(us8.j(j, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002);
                oqe oqeVar = ((kqe) k2eVar.a).r;
                oqeVar.getClass();
                oqeVar.g();
                oqeVar.j.b(exportExceptionD, 4, 2, 0).b();
                return;
            case 18:
                ((id9) this.b).a2();
                return;
            case 19:
                px9 px9Var = (px9) this.b;
                boolean zIsAlive = px9Var.o.isAlive();
                View view = px9Var.a;
                if (zIsAlive) {
                    px9Var.o.removeOnPreDrawListener(px9Var);
                } else {
                    view.getViewTreeObserver().removeOnPreDrawListener(px9Var);
                }
                view.removeOnAttachStateChangeListener(px9Var);
                return;
            case 20:
                ((AtomicBoolean) this.b).set(true);
                return;
            case 21:
                ParticipantStatesListenerProxy.raiseRunnable$lambda$0((ParticipantStatesListenerProxy) this.b);
                return;
            case 22:
                vja vjaVar = (vja) this.b;
                synchronized (vjaVar) {
                    while (i < vjaVar.Y.size()) {
                        try {
                            ((VideoTrack) vjaVar.Y.get(i)).removeSink((VideoSink) vjaVar.Z.get(i));
                            ((VideoTrack) vjaVar.Y.get(i)).removeSink((VideoSink) vjaVar.w0.get(i));
                            i++;
                        } finally {
                            return;
                        }
                    }
                }
                return;
            case 23:
                throw ((RuntimeException) this.b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                pva pvaVar = (pva) this.b;
                if (((zy9) pvaVar.c.getValue()).d() && ((rf4) pvaVar.b.getValue()).d()) {
                    udd.q("pva", "processScheduledPing: app is visible, ping and schedule");
                    ((gy9) ((pk) pvaVar.a.getValue())).H(true);
                    pvaVar.a();
                    o1d.y((luf) pvaVar.d.getValue());
                    return;
                }
                return;
            case 25:
                udd.q("mv4", "execute()");
                ((bv6) ((gl7) ((t97) ((mv4) this.b).b).getValue())).f();
                udd.q("mv4", "repository prefetch ok");
                return;
            case 26:
                ((b3b) this.b).q();
                return;
            case 27:
                k4b k4bVar = (k4b) this.b;
                int i3 = k4bVar.b;
                pc7 pc7Var = k4bVar.Y;
                if (i3 == 0) {
                    k4bVar.c = true;
                    pc7Var.d(nb7.ON_PAUSE);
                }
                if (k4bVar.a == 0 && k4bVar.c) {
                    pc7Var.d(nb7.ON_STOP);
                    k4bVar.o = true;
                    return;
                }
                return;
            case 28:
                RLottieDrawable rLottieDrawable = ((rwb) this.b).b;
                try {
                    rn0 rn0Var = rLottieDrawable.w1;
                    if (rn0Var != null) {
                        rn0Var.b();
                    }
                } catch (Throwable unused) {
                }
                RLottieDrawable.L1.post(rLottieDrawable.v1);
                return;
            default:
                ((cxb) this.b).w();
                return;
        }
    }
}
