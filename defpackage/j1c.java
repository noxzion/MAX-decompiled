package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Parcel;
import android.view.View;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.webrtc.CapturerObserver;
import org.webrtc.VideoFrame;

/* loaded from: classes.dex */
public final class j1c implements nn1, zhd, i36, CapturerObserver, uw9, hx9, n8c, c1g {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ j1c() {
        this.a = 6;
    }

    public static float c(int i, float[] fArr) {
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += fArr[i2];
        }
        if (i > 0) {
            return f / i;
        }
        return 0.0f;
    }

    public static hhd h(View view) {
        if (view instanceof AdapterView) {
            return new fpc(0);
        }
        if (view instanceof ScrollView) {
            return new fpc(3);
        }
        if (view instanceof RecyclerView) {
            return new gpc((RecyclerView) view);
        }
        if (view instanceof NestedScrollView) {
            return new fpc(2);
        }
        if (view instanceof HorizontalScrollView) {
            return new fpc(1);
        }
        if (view.getParent() instanceof View) {
            return h((View) view.getParent());
        }
        return null;
    }

    public static View i(View view) {
        if ((view instanceof AdapterView) || (view instanceof ScrollView) || (view instanceof RecyclerView) || (view instanceof NestedScrollView) || (view instanceof HorizontalScrollView)) {
            return view;
        }
        if (view.getParent() instanceof View) {
            return i((View) view.getParent());
        }
        return null;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        nsf nsfVarF = eaf.f(view, nsfVar);
        if (nsfVarF.a.m()) {
            return nsfVarF;
        }
        int iB = nsfVarF.b();
        Rect rect = (Rect) this.b;
        rect.left = iB;
        rect.top = nsfVarF.d();
        rect.right = nsfVarF.c();
        rect.bottom = nsfVarF.a();
        ViewPager viewPager = (ViewPager) this.c;
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            nsf nsfVarB = eaf.b(viewPager.getChildAt(i), nsfVarF);
            rect.left = Math.min(nsfVarB.b(), rect.left);
            rect.top = Math.min(nsfVarB.d(), rect.top);
            rect.right = Math.min(nsfVarB.c(), rect.right);
            rect.bottom = Math.min(nsfVarB.a(), rect.bottom);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVarF) : new csf(nsfVarF);
        dsfVar.f(qy6.b(i2, i3, i4, i5));
        return dsfVar.b();
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 4:
                ((zhd) this.b).a(obj);
                break;
            case 5:
                ((zhd) this.b).a(obj);
                break;
            case 6:
            default:
                e07.p("Unexpected result from SurfaceRequest. Surface was provided twice.", ((bb0) obj).a != 3);
                ((SurfaceTexture) this.b).release();
                jhe jheVar = ((ihe) this.c).a;
                if (jheVar.j != null) {
                    jheVar.j = null;
                    break;
                }
                break;
            case 7:
                e07.p(null, ((sn1) this.b).b(null));
                break;
        }
    }

    @Override // defpackage.n8c
    public void accept(Object obj, Object obj2) {
        u2g u2gVar;
        ib5 ib5Var;
        vde vdeVar = (vde) obj2;
        v2g v2gVar = (v2g) obj;
        ud udVar = (ud) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        v2gVar.getClass();
        lt4 lt4VarX = udVar.x();
        ih7 ih7Var = (ih7) lt4VarX.c;
        Objects.requireNonNull(ih7Var);
        ib5[] ib5VarArrH = v2gVar.h();
        boolean z = false;
        if (ib5VarArrH != null) {
            int i = 0;
            while (true) {
                if (i >= ib5VarArrH.length) {
                    ib5Var = null;
                    break;
                }
                ib5Var = ib5VarArrH[i];
                if ("location_updates_with_callback".equals(ib5Var.a)) {
                    break;
                } else {
                    i++;
                }
            }
            if (ib5Var != null && ib5Var.b() >= 1) {
                z = true;
            }
        }
        synchronized (v2gVar.P0) {
            try {
                u2g u2gVar2 = (u2g) v2gVar.P0.get(ih7Var);
                if (u2gVar2 == null || z) {
                    u2gVar = new u2g(udVar);
                    v2gVar.P0.put(ih7Var, u2gVar);
                } else {
                    ud udVar2 = u2gVar2.d;
                    synchronized (udVar2) {
                        lt4 lt4Var = (lt4) udVar2.c;
                        if (lt4Var != lt4VarX) {
                            lt4Var.b = null;
                            lt4Var.c = null;
                            udVar2.c = lt4VarX;
                        }
                    }
                    u2gVar = u2gVar2;
                    u2gVar2 = null;
                }
                if (z) {
                    g6g g6gVar = (g6g) v2gVar.o();
                    d3g d3gVar = new d3g(2, u2gVar2 == null ? null : u2gVar2, u2gVar, null, ih7Var.b + "@" + System.identityHashCode(ih7Var.a));
                    s2g s2gVar = new s2g(null, vdeVar);
                    Parcel parcelG0 = g6gVar.G0();
                    t1g.b(parcelG0, d3gVar);
                    t1g.b(parcelG0, locationRequest);
                    parcelG0.writeStrongBinder(s2gVar);
                    g6gVar.H0(parcelG0, 88);
                } else {
                    g6g g6gVar2 = (g6g) v2gVar.o();
                    f3g f3gVar = new f3g(1, new e3g(locationRequest, null, false, false, false, false, Long.MAX_VALUE), null, u2gVar, null, new q2g(vdeVar, u2gVar), ih7Var.b + "@" + System.identityHashCode(ih7Var.a));
                    Parcel parcelG02 = g6gVar2.G0();
                    t1g.b(parcelG02, f3gVar);
                    g6gVar2.H0(parcelG02, 59);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f79 b(ws8 ws8Var) {
        float f;
        int iS0 = ws8Var.s0();
        xm1 xm1Var = null;
        Long lValueOf = null;
        float f2 = 1.0f;
        boolean zU0 = false;
        boolean zU02 = false;
        for (int i = 0; i < iS0; i++) {
            if (i == 0) {
                int iV0 = ws8Var.v0();
                xm1 xm1Var2 = (xm1) ((ConcurrentHashMap) ((gvf) this.b).b).get(Integer.valueOf(iV0));
                if (xm1Var2 == null) {
                    throw new RuntimeException(wn6.h(iV0, "Can't find compact id for "));
                }
                xm1Var = xm1Var2;
            } else if (i == 1) {
                byte b = ws8Var.readByte();
                if (b == -54) {
                    f = ws8Var.m0(4).getFloat(ws8Var.z0);
                } else {
                    if (b != -53) {
                        throw ws8.r0("Float", b);
                    }
                    f = (float) ws8Var.m0(8).getDouble(ws8Var.z0);
                }
                f2 = f;
            } else if (i == 2) {
                zU0 = ws8Var.u0();
            } else if (i != 3) {
                if (i != 4) {
                    ws8Var.z();
                } else {
                    zU02 = ws8Var.u0();
                }
            } else if (ws8Var.n().a() == 3) {
                lValueOf = Long.valueOf(ws8Var.w0());
            }
        }
        if (xm1Var != null) {
            return new f79(xm1Var, f2, zU0, lValueOf, zU02);
        }
        throw new RuntimeException("Watch together parse error");
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        switch (this.a) {
            case 4:
                ((zhd) this.b).d(xi4Var);
                break;
            default:
                ((zhd) this.b).d(xi4Var);
                break;
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        switch (this.a) {
            case 7:
                if (th instanceof w4e) {
                    e07.p(null, ((ch7) this.c).cancel(false));
                    return;
                } else {
                    e07.p(null, ((sn1) this.b).b(null));
                    return;
                }
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    public void f(long j, ija ijaVar) {
        if (ijaVar.a() < 9) {
            return;
        }
        int iG = ijaVar.g();
        int iG2 = ijaVar.g();
        int iU = ijaVar.u();
        if (iG == 434 && iG2 == 1195456820 && iU == 3) {
            a06.r(j, ijaVar, (bpe[]) this.c);
        }
    }

    public void g(i75 i75Var, pse pseVar) {
        int i = 0;
        while (true) {
            bpe[] bpeVarArr = (bpe[]) this.c;
            if (i >= bpeVarArr.length) {
                return;
            }
            pseVar.a();
            pseVar.b();
            bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 3);
            xu5 xu5Var = (xu5) ((List) this.b).get(i);
            String str = xu5Var.n;
            oyb.c("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            uu5 uu5Var = new uu5();
            pseVar.b();
            uu5Var.a = pseVar.f;
            uu5Var.m = c49.l(str);
            uu5Var.e = xu5Var.e;
            uu5Var.d = xu5Var.d;
            uu5Var.F = xu5Var.G;
            uu5Var.p = xu5Var.q;
            bpeVarMo130B.e(new xu5(uu5Var));
            bpeVarArr[i] = bpeVarMo130B;
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[PHI: r7 r8
  0x00d7: PHI (r7v7 java.lang.Integer) = (r7v5 java.lang.Integer), (r7v5 java.lang.Integer), (r7v8 java.lang.Integer) binds: [B:58:0x010e, B:55:0x0105, B:37:0x00d5] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r8v8 java.lang.Integer) = (r8v5 java.lang.Integer), (r8v6 java.lang.Integer), (r8v5 java.lang.Integer) binds: [B:58:0x010e, B:55:0x0105, B:37:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.nn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(defpackage.y0c r20, defpackage.xbc r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j1c.j(y0c, xbc):void");
    }

    public oef k(ws8 ws8Var) {
        int iS0 = ws8Var.s0();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iS0; i++) {
            try {
                arrayList.add(b(ws8Var));
            } catch (Throwable th) {
                ((xwb) this.c).log("WatchTogetherUpdateParser", "Can't parse video state update " + th);
            }
        }
        return new oef(new g79(arrayList));
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        ((Map) ((d4b) this.c).c).remove((vde) this.b);
    }

    public void m() {
        k18 k18Var = (k18) this.b;
        if (k18Var.a) {
            k18Var.d();
            for (int i = 0; i < 2; i++) {
                ((float[]) k18Var.d)[i] = ((float[]) k18Var.f)[i];
                ((float[]) k18Var.e)[i] = ((float[]) k18Var.g)[i];
            }
            if (k18Var.a) {
                return;
            }
            k18Var.a = true;
        }
    }

    @Override // defpackage.c1g
    public Object n() {
        Context context = (Context) ((t4g) ((c1g) this.b)).a.a;
        if (context != null) {
            return new y5g(context, (d6g) ((c1g) this.c).n());
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStarted(boolean z) {
        z7f z7fVar = (z7f) this.c;
        ((xwb) z7fVar.c).log("VideoRecord", "Capture started (success=" + z + "), notify listener");
        lyf lyfVar = z7fVar.Z;
        if (lyfVar != null) {
            ((jl7) lyfVar.a).g.execute(new kyf(lyfVar, z, !z));
        }
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStopped() {
        z7f z7fVar = (z7f) this.c;
        ((xwb) z7fVar.c).log("VideoRecord", "Capture stopped, notify listener");
        lyf lyfVar = z7fVar.Z;
        if (lyfVar != null) {
            boolean z = false;
            ((jl7) lyfVar.a).g.execute(new kyf(lyfVar, z, z));
        }
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        Object objMo45apply;
        switch (this.a) {
            case 4:
                try {
                    ((mhd) this.c).c.accept(th);
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    th = new CompositeException(th, th2);
                }
                ((zhd) this.b).onError(th);
                break;
            default:
                aid aidVar = (aid) this.c;
                j26 j26Var = aidVar.b;
                zhd zhdVar = (zhd) this.b;
                if (j26Var != null) {
                    try {
                        objMo45apply = j26Var.mo45apply(th);
                    } catch (Throwable th3) {
                        ek8.a0(th3);
                        zhdVar.onError(new CompositeException(th, th3));
                        return;
                    }
                } else {
                    objMo45apply = aidVar.c;
                }
                if (objMo45apply != null) {
                    zhdVar.a(objMo45apply);
                    break;
                } else {
                    NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                    nullPointerException.initCause(th);
                    zhdVar.onError(nullPointerException);
                    break;
                }
        }
    }

    @Override // org.webrtc.CapturerObserver
    public void onFrameCaptured(VideoFrame videoFrame) {
        ((CapturerObserver) this.b).onFrameCaptured(videoFrame);
    }

    @Override // defpackage.nn1
    public void r(y0c y0cVar, IOException iOException) {
        ((k1c) this.b).c(iOException);
    }

    public /* synthetic */ j1c(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ j1c(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public j1c(k96 k96Var, View view) {
        this.a = 2;
        this.b = view;
    }

    public j1c(List list) {
        this.a = 10;
        this.b = list;
        this.c = new bpe[list.size()];
    }

    public j1c(ExecutorService executorService) {
        this.a = 1;
        this.c = new yr(0);
        this.b = executorService;
    }

    public j1c(k18 k18Var) {
        this.a = 9;
        this.c = null;
        this.b = k18Var;
        k18Var.h = this;
    }

    public j1c(ViewPager viewPager) {
        this.a = 12;
        this.c = viewPager;
        this.b = new Rect();
    }
}
