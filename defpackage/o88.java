package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import androidx.fragment.app.c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.WorkRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.ok.messages.media.mediabar.FrgLocalGif;
import ru.ok.messages.media.mediabar.FrgLocalMedia;
import ru.ok.messages.media.mediabar.FrgLocalPhoto;
import ru.ok.messages.media.mediabar.FrgLocalVideo;

/* loaded from: classes2.dex */
public final class o88 extends f6c implements lrd {
    public boolean A0;
    public final List B0;
    public final qk7 C0;
    public final HashMap D0;
    public final c X;
    public final uq7 Y;
    public final uq7 Z;
    public final pc7 o;
    public final uq7 w0;
    public mu7 x0;
    public final gvf y0;
    public boolean z0;

    public o88(b bVar, ArrayList arrayList, qk7 qk7Var) {
        vx5 vx5VarP = bVar.P();
        Object obj = null;
        this.Y = new uq7(obj);
        this.Z = new uq7(obj);
        this.w0 = new uq7(obj);
        gvf gvfVar = new gvf(15, false);
        gvfVar.b = new CopyOnWriteArrayList();
        this.y0 = gvfVar;
        this.z0 = false;
        this.A0 = false;
        this.X = vx5VarP;
        this.o = bVar.a;
        A(true);
        this.B0 = arrayList;
        this.C0 = qk7Var;
        this.D0 = new HashMap();
    }

    public static void C(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final boolean D(long j) {
        return j >= 0 && j < ((long) this.B0.size());
    }

    public final void E() {
        uq7 uq7Var;
        uq7 uq7Var2;
        a aVar;
        View viewL0;
        if (!this.A0 || this.X.Q()) {
            return;
        }
        bs bsVar = new bs(0);
        int i = 0;
        while (true) {
            uq7Var = this.Y;
            int iH = uq7Var.h();
            uq7Var2 = this.w0;
            if (i >= iH) {
                break;
            }
            long jE = uq7Var.e(i);
            if (!D(jE)) {
                bsVar.add(Long.valueOf(jE));
                uq7Var2.g(jE);
            }
            i++;
        }
        if (!this.z0) {
            this.A0 = false;
            for (int i2 = 0; i2 < uq7Var.h(); i2++) {
                long jE2 = uq7Var.e(i2);
                if (uq7Var2.d(jE2) < 0 && ((aVar = (a) uq7Var.c(jE2)) == null || (viewL0 = aVar.l0()) == null || viewL0.getParent() == null)) {
                    bsVar.add(Long.valueOf(jE2));
                }
            }
        }
        ur urVar = new ur(bsVar);
        while (urVar.hasNext()) {
            I(((Long) urVar.next()).longValue());
        }
    }

    public final FrgLocalMedia F(long j) {
        WeakReference weakReference = (WeakReference) this.D0.get(Long.valueOf(j));
        if (weakReference != null) {
            return (FrgLocalMedia) weakReference.get();
        }
        return null;
    }

    public final Long G(int i) {
        Long lValueOf = null;
        int i2 = 0;
        while (true) {
            uq7 uq7Var = this.w0;
            if (i2 >= uq7Var.h()) {
                return lValueOf;
            }
            if (((Integer) uq7Var.i(i2)).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(uq7Var.e(i2));
            }
            i2++;
        }
    }

    public final void H(ey5 ey5Var) {
        a aVar = (a) this.Y.c(ey5Var.X);
        if (aVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) ey5Var.a;
        View viewL0 = aVar.l0();
        if (!aVar.p0() && viewL0 != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        boolean zP0 = aVar.p0();
        c cVar = this.X;
        if (zP0 && viewL0 == null) {
            ((CopyOnWriteArrayList) cVar.o.c).add(new kx5(new duf(this, aVar, frameLayout)));
            return;
        }
        if (aVar.p0() && viewL0.getParent() != null) {
            if (viewL0.getParent() != frameLayout) {
                C(viewL0, frameLayout);
                return;
            }
            return;
        }
        if (aVar.p0()) {
            C(viewL0, frameLayout);
            return;
        }
        if (cVar.Q()) {
            if (cVar.J) {
                return;
            }
            this.o.a(new z84(this, ey5Var));
            return;
        }
        ((CopyOnWriteArrayList) cVar.o.c).add(new kx5(new duf(this, aVar, frameLayout)));
        gvf gvfVar = this.y0;
        gvfVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) gvfVar.b).iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
        try {
            aVar.a1(false);
            hd0 hd0Var = new hd0(cVar);
            hd0Var.f(0, aVar, "f" + ey5Var.X, 1);
            hd0Var.i(aVar, ob7.o);
            hd0Var.e();
            this.x0.b(false);
        } finally {
            gvf.e(arrayList);
        }
    }

    public final void I(long j) {
        ViewParent parent;
        uq7 uq7Var = this.Y;
        a aVar = (a) uq7Var.c(j);
        if (aVar == null) {
            return;
        }
        if (aVar.l0() != null && (parent = aVar.l0().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zD = D(j);
        uq7 uq7Var2 = this.Z;
        if (!zD) {
            uq7Var2.g(j);
        }
        if (!aVar.p0()) {
            uq7Var.g(j);
            return;
        }
        c cVar = this.X;
        if (cVar.Q()) {
            this.A0 = true;
            return;
        }
        boolean zP0 = aVar.p0();
        gvf gvfVar = this.y0;
        if (zP0 && D(j)) {
            gvfVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) gvfVar.b).iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
            fx5 fx5VarB0 = cVar.b0(aVar);
            gvf.e(arrayList);
            uq7Var2.f(j, fx5VarB0);
        }
        gvfVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((CopyOnWriteArrayList) gvfVar.b).iterator();
        if (it2.hasNext()) {
            hr1.r(it2.next());
            throw null;
        }
        try {
            hd0 hd0Var = new hd0(cVar);
            hd0Var.h(aVar);
            hd0Var.e();
            uq7Var.g(j);
        } finally {
            gvf.e(arrayList2);
        }
    }

    @Override // defpackage.lrd
    public final Parcelable a() {
        uq7 uq7Var = this.Y;
        int iH = uq7Var.h();
        uq7 uq7Var2 = this.Z;
        Bundle bundle = new Bundle(uq7Var2.h() + iH);
        for (int i = 0; i < uq7Var.h(); i++) {
            long jE = uq7Var.e(i);
            a aVar = (a) uq7Var.c(jE);
            if (aVar != null && aVar.p0()) {
                this.X.W(bundle, us8.i(jE, "f#"), aVar);
            }
        }
        for (int i2 = 0; i2 < uq7Var2.h(); i2++) {
            long jE2 = uq7Var2.e(i2);
            if (D(jE2)) {
                bundle.putParcelable(us8.i(jE2, "s#"), (Parcelable) uq7Var2.c(jE2));
            }
        }
        return bundle;
    }

    @Override // defpackage.lrd
    public final void c(Parcelable parcelable) throws NumberFormatException {
        String next;
        uq7 uq7Var = this.Z;
        if (uq7Var.h() == 0) {
            uq7 uq7Var2 = this.Y;
            if (uq7Var2.h() == 0) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(o88.class.getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (uq7Var2.h() == 0) {
                            return;
                        }
                        this.A0 = true;
                        this.z0 = true;
                        E();
                        Handler handler = new Handler(Looper.getMainLooper());
                        re reVar = new re(26, this);
                        this.o.a(new z84(handler, 2, reVar));
                        handler.postDelayed(reVar, WorkRequest.MIN_BACKOFF_MILLIS);
                        return;
                    }
                    next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        uq7Var2.f(Long.parseLong(next.substring(2)), this.X.H(next, bundle));
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            break;
                        }
                        long j = Long.parseLong(next.substring(2));
                        fx5 fx5Var = (fx5) bundle.getParcelable(next);
                        if (D(j)) {
                            uq7Var.f(j, fx5Var);
                        }
                    }
                }
                throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.B0.size();
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        return i;
    }

    @Override // defpackage.f6c
    public final void q(RecyclerView recyclerView) {
        e07.k(this.x0 == null);
        mu7 mu7Var = new mu7(this);
        this.x0 = mu7Var;
        ViewPager2 viewPager2A = mu7.a(recyclerView);
        mu7Var.e = viewPager2A;
        hg0 hg0Var = new hg0(8, mu7Var);
        mu7Var.b = hg0Var;
        viewPager2A.b(hg0Var);
        jw4 jw4Var = new jw4(2, mu7Var);
        mu7Var.c = jw4Var;
        z(jw4Var);
        d6c d6cVar = new d6c(5, mu7Var);
        mu7Var.d = d6cVar;
        this.o.a(d6cVar);
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        a frgLocalPhoto;
        Bundle bundle;
        ey5 ey5Var = (ey5) b7cVar;
        long j = ey5Var.X;
        FrameLayout frameLayout = (FrameLayout) ey5Var.a;
        int id = frameLayout.getId();
        Long lG = G(id);
        uq7 uq7Var = this.w0;
        if (lG != null && lG.longValue() != j) {
            I(lG.longValue());
            uq7Var.g(lG.longValue());
        }
        uq7Var.f(j, Integer.valueOf(id));
        long j2 = i;
        uq7 uq7Var2 = this.Y;
        if (uq7Var2.d(j2) < 0) {
            tk7 tk7Var = (tk7) this.B0.get(i);
            String strA = tk7Var.a();
            qk7 qk7Var = this.C0;
            String str = qk7Var.Y;
            Bundle bundle2 = null;
            boolean zC = ct0.c(strA != null ? Uri.parse(strA) : null, str != null ? Uri.parse(str) : null);
            HashMap map = this.D0;
            int i2 = tk7Var.a;
            long j3 = tk7Var.b;
            if (i2 != 1) {
                if (i2 != 3) {
                    throw new IllegalStateException(wn6.h(i2, "media type should be known, type = "));
                }
                frgLocalPhoto = new FrgLocalVideo();
                frgLocalPhoto.Y0(FrgLocalMedia.t1(tk7Var, zC, qk7Var));
                map.put(Long.valueOf(j3), new WeakReference(frgLocalPhoto));
            } else if (tk7Var.d()) {
                frgLocalPhoto = new FrgLocalGif();
                frgLocalPhoto.Y0(FrgLocalMedia.t1(tk7Var, zC, qk7Var));
                map.put(Long.valueOf(j3), new WeakReference(frgLocalPhoto));
            } else {
                frgLocalPhoto = new FrgLocalPhoto();
                frgLocalPhoto.Y0(FrgLocalMedia.t1(tk7Var, zC, qk7Var));
                map.put(Long.valueOf(j3), new WeakReference(frgLocalPhoto));
            }
            fx5 fx5Var = (fx5) this.Z.c(j2);
            if (frgLocalPhoto.J0 != null) {
                throw new IllegalStateException("Fragment already added");
            }
            if (fx5Var != null && (bundle = fx5Var.a) != null) {
                bundle2 = bundle;
            }
            frgLocalPhoto.b = bundle2;
            uq7Var2.f(j2, frgLocalPhoto);
        }
        if (frameLayout.isAttachedToWindow()) {
            H(ey5Var);
        }
        E();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = ey5.J0;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new ey5(frameLayout);
    }

    @Override // defpackage.f6c
    public final void u(RecyclerView recyclerView) {
        mu7 mu7Var = this.x0;
        mu7Var.getClass();
        mu7.a(recyclerView).g((hg0) mu7Var.b);
        jw4 jw4Var = (jw4) mu7Var.c;
        o88 o88Var = (o88) mu7Var.f;
        o88Var.B(jw4Var);
        o88Var.o.f((d6c) mu7Var.d);
        mu7Var.e = null;
        this.x0 = null;
    }

    @Override // defpackage.f6c
    public final /* bridge */ /* synthetic */ boolean v(b7c b7cVar) {
        return true;
    }

    @Override // defpackage.f6c
    public final void w(b7c b7cVar) {
        H((ey5) b7cVar);
        E();
    }

    @Override // defpackage.f6c
    public final void y(b7c b7cVar) {
        Long lG = G(((FrameLayout) ((ey5) b7cVar).a).getId());
        if (lG != null) {
            I(lG.longValue());
            this.w0.g(lG.longValue());
        }
    }
}
