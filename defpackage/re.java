package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.biometric.FingerprintDialogFragment;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.chats.list.ChatsListWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.folders.list.FoldersListScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.messages.messages.widgets.Chronometer;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class re implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ re(int i, View view, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        nma nmaVar;
        switch (this.a) {
            case 0:
                se seVar = (se) this.b;
                seVar.unscheduleSelf(this);
                seVar.invalidateSelf();
                return;
            case 1:
                synchronized (((wf) this.b)) {
                    wf wfVar = (wf) this.b;
                    wfVar.a = false;
                    if (((b69) wfVar.o).now() - wfVar.b > 2000) {
                        lm0 lm0Var = (lm0) ((wf) this.b).Y;
                        if (lm0Var != null) {
                            if (lm0Var.X) {
                                sm0 sm0Var = lm0Var.Y;
                                if (sm0Var != null) {
                                    sm0Var.n();
                                }
                            } else {
                                lm0Var.clear();
                            }
                        }
                    } else {
                        ((wf) this.b).b();
                    }
                }
                return;
            case 2:
                ((yv1) this.b).resumeWith(jue.a);
                return;
            case 3:
                zg7 zg7Var = (zg7) this.b;
                if (zg7Var.D0) {
                    boolean z = zg7Var.B0;
                    h80 h80Var = zg7Var.a;
                    if (z) {
                        zg7Var.B0 = false;
                        h80Var.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        h80Var.e = jCurrentAnimationTimeMillis;
                        h80Var.g = -1L;
                        h80Var.f = jCurrentAnimationTimeMillis;
                        h80Var.h = 0.5f;
                    }
                    if ((h80Var.g > 0 && AnimationUtils.currentAnimationTimeMillis() > h80Var.g + h80Var.i) || !zg7Var.e()) {
                        zg7Var.D0 = false;
                        return;
                    }
                    boolean z2 = zg7Var.C0;
                    View view = zg7Var.c;
                    if (z2) {
                        zg7Var.C0 = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (h80Var.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = h80Var.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - h80Var.f;
                    h80Var.f = jCurrentAnimationTimeMillis2;
                    zg7Var.F0.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * h80Var.d));
                    WeakHashMap weakHashMap = eaf.a;
                    view.postOnAnimation(this);
                    return;
                }
                return;
            case 4:
                int i = z0b.A0;
                ((z0b) this.b).setHalfScreen(null);
                return;
            case 5:
                for (Thread thread : rn0.x.keySet()) {
                    if (!thread.isAlive()) {
                        rn0.x.remove(thread);
                    }
                }
                if (rn0.x.isEmpty()) {
                    rn0.y = false;
                    return;
                } else {
                    je.e(((rn0) this.b).p, MultiFileUploader.UPLOAD_NEXT_INTERVAL);
                    return;
                }
            case 6:
                bq0 bq0Var = (bq0) this.b;
                bq0Var.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) bq0Var.e;
                iaf iafVar = bottomSheetBehavior.M;
                if (iafVar != null && iafVar.f()) {
                    bq0Var.b(bq0Var.b);
                    return;
                } else {
                    if (bottomSheetBehavior.L == 2) {
                        bottomSheetBehavior.L(bq0Var.b);
                        return;
                    }
                    return;
                }
            case 7:
                tc1 tc1Var = (tc1) this.b;
                Iterator it = tc1Var.i.iterator();
                while (it.hasNext()) {
                    ((um1) ((sc1) it.next())).l.a(tc1Var.a);
                }
                rc1 rc1Var = tc1Var.e;
                rc1Var.getClass();
                try {
                    rc1Var.k.postDelayed(this, MultiFileUploader.UPLOAD_NEXT_INTERVAL);
                    return;
                } catch (IllegalStateException e) {
                    rc1Var.a.reportException(rc1Var.j, "OpenGL tread died, is it fine?", e);
                    return;
                }
            case 8:
                p32 p32Var = (p32) this.b;
                p32Var.S0 = false;
                p32Var.requestLayout();
                return;
            case 9:
                ((a9a) this.b).setAppearance(p8a.a);
                return;
            case 10:
                k77[] k77VarArr = ChatsListWidget.O0;
                ChatsListWidget chatsListWidget = (ChatsListWidget) this.b;
                if (!((hq2) chatsListWidget.o0().J0.getValue()).b && ((hq2) chatsListWidget.o0().K0.a.getValue()).a.isEmpty() && ((List) chatsListWidget.o0().N0.a.getValue()).isEmpty()) {
                    chatsListWidget.N0.b(Collections.singletonList(new pma(0)));
                    return;
                }
                return;
            case 11:
                Chronometer chronometer = (Chronometer) this.b;
                if (chronometer.B0) {
                    chronometer.k(SystemClock.elapsedRealtime());
                    chronometer.postDelayed(chronometer.K0, 1000L);
                    return;
                }
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                la4 la4Var = (la4) this.b;
                try {
                    Runnable runnable = (Runnable) la4Var.o.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        int i2 = la4.w0;
                        m75.d(la4.class, la4Var.a, "%s: Worker has nothing to run");
                    }
                    int iDecrementAndGet = la4Var.Y.decrementAndGet();
                    if (!la4Var.o.isEmpty()) {
                        la4Var.b();
                        return;
                    } else {
                        int i3 = la4.w0;
                        m75.e(la4.class, "%s: worker finished; %d workers left", la4Var.a, Integer.valueOf(iDecrementAndGet));
                        return;
                    }
                } catch (Throwable th) {
                    int iDecrementAndGet2 = la4Var.Y.decrementAndGet();
                    if (la4Var.o.isEmpty()) {
                        int i4 = la4.w0;
                        m75.e(la4.class, "%s: worker finished; %d workers left", la4Var.a, Integer.valueOf(iDecrementAndGet2));
                    } else {
                        la4Var.b();
                    }
                    throw th;
                }
            case 13:
                ((s16) this.b).invoke();
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                synchronized (((bd4) this.b).b) {
                    bd4 bd4Var = (bd4) this.b;
                    ArrayList arrayList2 = (ArrayList) bd4Var.X;
                    arrayList = (ArrayList) bd4Var.o;
                    bd4Var.X = arrayList;
                    bd4Var.o = arrayList2;
                }
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((k0) ((ad4) ((ArrayList) ((bd4) this.b).X).get(i5))).n();
                }
                ((ArrayList) ((bd4) this.b).X).clear();
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                DialogFragment dialogFragment = (DialogFragment) this.b;
                dialogFragment.s1.onDismiss(dialogFragment.A1);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ji4 ji4Var = (ji4) this.b;
                if (!ji4Var.a.isEmpty()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int size2 = ji4Var.a.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        gi4 gi4Var = (gi4) ji4Var.a.get(i6);
                        if (gi4Var.c < jElapsedRealtime - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                            gi4Var.a.getLooper().quit();
                            ji4Var.a.remove(i6);
                            ji4Var.e--;
                            i6--;
                            size2--;
                        }
                        i6++;
                    }
                }
                if (ji4Var.a.isEmpty() && ji4Var.c.isEmpty()) {
                    ji4Var.h = false;
                    return;
                } else {
                    je.e(this, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                    ji4Var.h = true;
                    return;
                }
            case LangUtils.HASH_SEED /* 17 */:
                ki4 ki4Var = (ki4) this.b;
                if (!ki4Var.a.isEmpty()) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    int i7 = 0;
                    while (i7 < ki4Var.a.size()) {
                        gi4 gi4Var2 = (gi4) ki4Var.a.get(i7);
                        if (gi4Var2.c < jElapsedRealtime2 - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                            gi4Var2.a.getLooper().quit();
                            ki4Var.a.remove(i7);
                            ki4Var.e--;
                            i7--;
                        }
                        i7++;
                    }
                }
                if (ki4Var.a.isEmpty() && ki4Var.c.isEmpty()) {
                    ki4Var.h = false;
                    return;
                } else {
                    ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).schedule(this, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
                    ki4Var.h = true;
                    return;
                }
            case 18:
                yo4 yo4Var = (yo4) this.b;
                yo4Var.D0 = null;
                yo4Var.drawableStateChanged();
                return;
            case 19:
                ((AtomicBoolean) ((sy4) this.b).b).set(true);
                return;
            case 20:
                s85 s85Var = (s85) this.b;
                int i8 = s85Var.P0;
                ValueAnimator valueAnimator = s85Var.O0;
                if (i8 == 1) {
                    valueAnimator.cancel();
                } else if (i8 != 2) {
                    return;
                }
                s85Var.P0 = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 21:
                FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) this.b;
                Context contextE0 = fingerprintDialogFragment.e0();
                if (contextE0 == null) {
                    return;
                }
                fingerprintDialogFragment.H1.h(1);
                fingerprintDialogFragment.H1.g(contextE0.getString(gtb.fingerprint_dialog_touch_sensor));
                return;
            case 22:
                k77[] k77VarArr2 = FoldersListScreen.Z;
                FoldersListScreen foldersListScreen = (FoldersListScreen) this.b;
                foldersListScreen.getClass();
                ((RecyclerView) foldersListScreen.Y.T0(foldersListScreen, FoldersListScreen.Z[0])).Y();
                return;
            case 23:
                xr7 xr7Var = (xr7) ((a30) this.b).b;
                oma omaVar = oma.FOLDERS_INIT_TO_RENDER;
                jc9 jc9Var = xr7Var.e;
                nma nmaVar2 = (nma) jc9Var.f(omaVar);
                if (nmaVar2 == null || nmaVar2.e != -1 || (nmaVar = (nma) jc9Var.f(omaVar)) == null) {
                    return;
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                nmaVar.e = jElapsedRealtime3 - nmaVar.b;
                nma nmaVar3 = (nma) jc9Var.f(oma.CHATS_INIT_TO_RENDER);
                if (nmaVar3 == null || nmaVar3.e != -1) {
                    xr7Var.f(jElapsedRealtime3);
                    return;
                }
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                a aVar = (a) this.b;
                if (aVar.b1 != null) {
                    aVar.b0().getClass();
                    return;
                }
                return;
            case 25:
                ((c) this.b).A(true);
                return;
            case 26:
                o88 o88Var = (o88) this.b;
                o88Var.z0 = false;
                o88Var.E();
                return;
            case 27:
                ((ch7) this.b).cancel(true);
                return;
            case 28:
                b46 b46Var = (b46) this.b;
                GLES20.glDeleteTextures(1, new int[]{b46Var.c}, 0);
                b46Var.c = -1;
                return;
            default:
                jj7 jj7Var = (jj7) this.b;
                if (((ud6) jj7Var.c).a.getAndSet(null) != null) {
                    ((Handler) jj7Var.a).removeCallbacks((ud6) jj7Var.c);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ re(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
