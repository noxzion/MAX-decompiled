package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import one.me.calls.ui.ui.pip.PipScreen;
import one.me.chatmedia.viewer.photo.GifViewerWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class gvf implements uw9, ta9, of3, ot4, b9f, ys, lwa, ju1, Provider, htd {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ gvf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static Object a(String str) {
        ClassLoader classLoader = gvf.class.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return classLoader.loadClass(str).getField("INSTANCE").get(null);
    }

    public static void e(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public static gvf f() {
        boolean z;
        synchronized (bg9.class) {
            z = bg9.a;
        }
        if (!z && bg9.class.getClassLoader() != ClassLoader.getSystemClassLoader()) {
            g();
            throw null;
        }
        synchronized (gvf.class) {
            h("JNI");
            throw null;
        }
    }

    public static gvf g() {
        if (!pze.b) {
            synchronized (gvf.class) {
                h("JavaSafe");
                throw null;
            }
        }
        try {
            synchronized (gvf.class) {
                h("JavaUnsafe");
                throw null;
            }
        } finally {
        }
    }

    public static void h(String str) {
        try {
            new gvf(str);
            throw null;
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.b9f
    public void G(Surface surface) {
        String str = ((GifViewerWidget) this.b).a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. Video viewer, set surface " + surface, null);
        }
        k7f k7fVarO0 = ((GifViewerWidget) this.b).o0();
        if (k7fVarO0 != null) {
            k7fVarO0.L0(surface);
        }
    }

    @Override // defpackage.ta9
    public void H() {
        v40.c((v40) this.b);
    }

    @Override // defpackage.ta9
    public void I() {
        v40.c((v40) this.b);
    }

    @Override // defpackage.ta9
    public void K() {
        v40.c((v40) this.b);
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        boolean z;
        boolean z2;
        nsf nsfVarB = nsfVar;
        int iD = nsfVar.d();
        dn dnVar = (dn) this.b;
        dnVar.getClass();
        int iD2 = nsfVar.d();
        ActionBarContextView actionBarContextView = dnVar.K0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dnVar.K0.getLayoutParams();
            if (dnVar.K0.isShown()) {
                if (dnVar.r1 == null) {
                    dnVar.r1 = new Rect();
                    dnVar.s1 = new Rect();
                }
                Rect rect = dnVar.r1;
                Rect rect2 = dnVar.s1;
                rect.set(nsfVar.b(), nsfVar.d(), nsfVar.c(), nsfVar.a());
                ncf.a(dnVar.P0, rect, rect2);
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup = dnVar.P0;
                WeakHashMap weakHashMap = eaf.a;
                nsf nsfVarA = u9f.a(viewGroup);
                int iB = nsfVarA == null ? 0 : nsfVarA.b();
                int iC = nsfVarA == null ? 0 : nsfVarA.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                Context context = dnVar.z0;
                if (i <= 0 || dnVar.R0 != null) {
                    View view2 = dnVar.R0;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            dnVar.R0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    dnVar.R0 = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    dnVar.P0.addView(dnVar.R0, -1, layoutParams);
                }
                View view4 = dnVar.R0;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = dnVar.R0;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? hq3.a(context, lmb.abc_decor_view_status_guard_light) : hq3.a(context, lmb.abc_decor_view_status_guard));
                }
                if (!dnVar.W0 && z) {
                    iD2 = 0;
                }
                boolean z3 = z;
                z = z2;
                z = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z = false;
            }
            if (z) {
                dnVar.K0.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = dnVar.R0;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = nsfVar.b();
            int iC2 = nsfVar.c();
            int iA = nsfVar.a();
            esf dsfVar = Build.VERSION.SDK_INT >= 30 ? new dsf(nsfVarB) : new csf(nsfVarB);
            dsfVar.f(qy6.b(iB2, iD2, iC2, iA));
            nsfVarB = dsfVar.b();
        }
        return eaf.f(view, nsfVarB);
    }

    @Override // defpackage.b9f
    public int M0() {
        v2f v2fVar = ((GifViewerWidget) this.b).w0;
        if (v2fVar != null) {
            return v2fVar.getHeight();
        }
        return 0;
    }

    @Override // defpackage.ta9
    public void N() {
        v40.c((v40) this.b);
    }

    @Override // defpackage.b9f
    public int R() {
        v2f v2fVar = ((GifViewerWidget) this.b).w0;
        if (v2fVar != null) {
            return v2fVar.getWidth();
        }
        return 0;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 7:
                Throwable th = (Throwable) obj;
                wy1 wy1Var = (wy1) this.b;
                udd.s(wy1Var.Z, "onUploadFailed: failed", th);
                jee jeeVarS = wy1Var.s();
                long j = wy1Var.b;
                jeeVarS.d(j);
                wy1Var.z();
                wy1Var.y();
                wy1Var.t().c(new jh0(j, th instanceof TamErrorException ? ((TamErrorException) th).a : new uae("internal-error", th.toString(), null)));
                break;
            case 20:
                udd.s(((zs8) this.b).getClass().getName(), "fail restore uploads", (Throwable) obj);
                break;
            default:
                udd.q(((h6e) this.b).b, "Connection restored");
                break;
        }
    }

    @Override // defpackage.lwa
    public void b() {
        PipScreen pipScreen = (PipScreen) this.b;
        if (!pipScreen.getRouter().n()) {
            pipScreen.requireActivity().finish();
            return;
        }
        im imVarRequireActivity = pipScreen.requireActivity();
        Intent intent = new Intent(pipScreen.requireActivity(), pipScreen.requireActivity().getClass());
        intent.setFlags(131072);
        imVarRequireActivity.startActivity(intent);
    }

    @Override // defpackage.ot4
    public void c(a06 a06Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new v93(0, "EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new g5(this, a06Var, threadPoolExecutor, 27));
    }

    public String d(xo0 xo0Var, uj3 uj3Var) {
        if (uj3Var != null) {
            if (((n62) this.b) != n62.a) {
                return me4.i(ehe.c(uj3Var.A0), " /", xo0Var.b);
            }
        }
        return rf0.h("/", xo0Var.b);
    }

    @Override // javax.inject.Provider
    public Object get() {
        eye eyeVar = (eye) ((Provider) this.b).get();
        HashMap map = new HashMap();
        t3b t3bVar = t3b.a;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        Long l = 86400000L;
        map.put(t3bVar, new qa0(Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).longValue(), l.longValue(), setEmptySet));
        t3b t3bVar2 = t3b.c;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        Long l2 = 1000L;
        Long l3 = 86400000L;
        map.put(t3bVar2, new qa0(l2.longValue(), l3.longValue(), setEmptySet2));
        t3b t3bVar3 = t3b.b;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Long l4 = 86400000L;
        Long l5 = 86400000L;
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(tmc.b)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(t3bVar3, new qa0(l4.longValue(), l5.longValue(), setUnmodifiableSet));
        if (eyeVar == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (map.keySet().size() < t3b.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new pa0(eyeVar, map);
    }

    public void i(wt1 wt1Var) {
        ykb ykbVar = ((vkb) this.b).o;
        if (ykbVar == null) {
            ykbVar = null;
        }
        ykbVar.getClass();
        udd.t("QuickCameraViewModel", "onCameraError", wt1Var);
    }

    @Override // defpackage.b9f
    public int j() {
        v2f v2fVar = ((GifViewerWidget) this.b).w0;
        return 2;
    }

    public void k() {
        pqe pqeVar = (pqe) this.b;
        pqeVar.H0 = true;
        if (!pqeVar.A0.isEmpty()) {
            pqeVar.b();
            return;
        }
        rc4 rc4Var = pqeVar.D0;
        rc4Var.getClass();
        rc4Var.f();
    }

    @Override // defpackage.ys
    public at l(gs4 gs4Var, Looper looper, zs zsVar, s93 s93Var) {
        return new sp6(gs4Var, zsVar, (sz3) ((wm0) this.b), s93Var.a);
    }

    @Override // defpackage.htd
    public void m(ktd ktdVar) {
        ((xud) this.b).Y.a(ktdVar);
    }

    @Override // defpackage.ta9
    public void n() {
        v40.c((v40) this.b);
    }

    public void o() {
        long j;
        uy3 uy3Var = (uy3) this.b;
        synchronized (vx3.d) {
            try {
                j = vx3.e ? vx3.f : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        uy3Var.L = j;
        uy3Var.y(true);
    }

    @Override // defpackage.b9f
    public void onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        String str = ((GifViewerWidget) this.b).a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. Video viewer, surface destroyed " + surfaceTexture, null);
        }
    }

    public kn1 p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("participants");
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                JSONObject jSONObject3 = jSONObject2.getJSONObject("id");
                arrayList.add(new cn1(new dn1(ge1.a(jSONObject3.getString("id")), jSONObject3.getLong("addedTs")), x87.m(jSONObject2)));
            }
            return new kn1(arrayList, jSONObject.optInt("totalCount", 0), jSONObject.optBoolean("hasMore", false));
        } catch (JSONException e) {
            ((xwb) this.b).log("WaitingRoomParticipantsParser", "can't parse waiting room participants " + e.getMessage());
            return null;
        }
    }

    @Override // defpackage.ta9
    public void q() {
        v40.c((v40) this.b);
    }

    public ge1 r(int i) {
        xm1 xm1Var = (xm1) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i));
        if (xm1Var != null) {
            return xm1Var.b;
        }
        return null;
    }

    public int s(int i) {
        int i2;
        xld xldVar;
        xld[] xldVarArr = (xld[]) this.b;
        int length = xldVarArr.length - 1;
        int i3 = 0;
        while (i3 <= length && (xldVar = xldVarArr[(i2 = (i3 + length) >>> 1)]) != null) {
            int i4 = xldVar.b;
            int i5 = xldVar.a;
            if (i >= i5 && i < i4) {
                return i2;
            }
            if (i4 <= i) {
                i3 = i2 + 1;
            } else if (i5 > i) {
                length = i2 - 1;
            }
        }
        return -1;
    }

    @Override // defpackage.htd
    public void t(ktd ktdVar) {
        u68 u68Var = (u68) ((xud) this.b).Y.a.b.getValue();
        u68Var.getClass();
        r68 r68Var = new r68(ktdVar.a);
        l05 l05Var = u68Var.X;
        taf.o(l05Var, r68Var);
        taf.o(l05Var, q68.a);
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return gvf.class.getSimpleName() + ":" + ((String) this.b);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ta9
    public void z() {
        v40.c((v40) this.b);
    }

    public /* synthetic */ gvf(int i, boolean z) {
        this.a = i;
    }

    public gvf(Spannable spannable) {
        Object[] spans;
        this.a = 26;
        try {
            spans = spannable.getSpans(0, spannable.length(), yu4.class);
        } catch (Throwable unused) {
            spans = null;
        }
        yu4[] yu4VarArr = (yu4[]) (spans == null ? new yu4[0] : spans);
        this.b = new xld[yu4VarArr.length];
        int length = yu4VarArr.length;
        for (int i = 0; i < length; i++) {
            ((xld[]) this.b)[i] = new xld(spannable.getSpanStart(yu4VarArr[i]), spannable.getSpanEnd(yu4VarArr[i]));
        }
        Arrays.sort((xld[]) this.b);
    }

    public gvf(int i) {
        this.a = i;
        switch (i) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                this.b = Handler.createAsync(Looper.getMainLooper());
                break;
            case 18:
                this.b = new ConcurrentHashMap();
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                this.b = a06.g;
                break;
            case 25:
                this.b = new r7e(new vfc(24));
                break;
            case 29:
                this.b = new SparseArray();
                break;
            default:
                this.b = new d1c(kee.h, TimeUnit.MINUTES);
                break;
        }
    }

    public gvf(Context context) {
        this.a = 13;
        this.b = context.getApplicationContext();
    }

    public gvf(String str) {
        this.a = 0;
        this.b = str;
        hr1.r(a("net.jpountz.xxhash.XXHash32".concat(str)));
        hr1.r(a("net.jpountz.xxhash.StreamingXXHash32" + str + "$Factory"));
        hr1.r(a("net.jpountz.xxhash.XXHash64".concat(str)));
        hr1.r(a("net.jpountz.xxhash.StreamingXXHash64" + str + "$Factory"));
        Random random = new Random();
        random.nextBytes(new byte[100]);
        random.nextInt();
        throw null;
    }
}
