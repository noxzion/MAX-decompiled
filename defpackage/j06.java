package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.CamcorderProfile;
import android.os.Parcel;
import android.view.View;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.google.android.material.tabs.TabLayout;
import java.util.Iterator;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public class j06 implements bi, i13, v1b, oq1, vze, gg9, p8f, n8c {
    public static final j06 a = new j06();
    public static final j06 b = new j06();
    public static final j06 c = new j06();
    public static final j06 o = new j06();
    public static final j06 X = new j06();
    public static final lpa Y = new lpa(22);
    public static final j06 Z = new j06();

    public static RectF c(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.W0 || !(view instanceof l9e)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        l9e l9eVar = (l9e) view;
        int contentWidth = l9eVar.getContentWidth();
        int contentHeight = l9eVar.getContentHeight();
        int iM = (int) gwf.m(l9eVar.getContext(), 24);
        if (contentWidth < iM) {
            contentWidth = iM;
        }
        int right = (l9eVar.getRight() + l9eVar.getLeft()) / 2;
        int bottom = (l9eVar.getBottom() + l9eVar.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    public static zyb d(int i) {
        Object next;
        pz4 pz4Var = zyb.X;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((zyb) next).a == i) {
                break;
            }
        }
        zyb zybVar = (zyb) next;
        if (zybVar != null) {
            return zybVar;
        }
        throw new IllegalArgumentException(wn6.h(i, "Unknown reactionType = "));
    }

    public static kc5 f(String str) {
        Object next;
        if (str == null || h0e.c0(str)) {
            return kc5.c;
        }
        String upperCase = h0e.B0(str).toString().toUpperCase(Locale.US);
        if (upperCase.length() > 4) {
            return kc5.c;
        }
        pz4 pz4Var = kc5.X;
        int size = pz4Var.getSize();
        pz4Var.getClass();
        u1 u1Var = new u1(0, new w1(pz4Var, 1, size));
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (hhd.f(((kc5) next).name(), upperCase)) {
                break;
            }
        }
        kc5 kc5Var = (kc5) next;
        return kc5Var == null ? kc5.c : kc5Var;
    }

    @Override // defpackage.oq1
    public CamcorderProfile a(int i, int i2) {
        return CamcorderProfile.get(i, i2);
    }

    @Override // defpackage.n8c
    public void accept(Object obj, Object obj2) {
        w3g w3gVar = (w3g) ((p2g) obj).o();
        x4g x4gVar = new x4g((vde) obj2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i = c2g.a;
        parcelObtain.writeInt(1);
        ek8.o0(parcelObtain, ek8.n0(parcelObtain, 20293));
        parcelObtain.writeStrongBinder(x4gVar);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            w3gVar.c.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // defpackage.oq1
    public boolean b(int i, int i2) {
        return CamcorderProfile.hasProfile(i, i2);
    }

    @Override // defpackage.gg9
    public void e(String str) {
    }

    public void g(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFC = c(tabLayout, view);
        RectF rectFC2 = c(tabLayout, view2);
        drawable.setBounds(og.c((int) rectFC.left, f, (int) rectFC2.left), drawable.getBounds().top, og.c((int) rectFC.right, f, (int) rectFC2.right), drawable.getBounds().bottom);
    }

    @Override // defpackage.vze
    public int i(Object obj) {
        return ((b13) obj).getSizeInBytes();
    }

    @Override // defpackage.gg9
    public void j(String str, Throwable th) {
    }

    @Override // defpackage.p8f
    public void k(VideoSink$VideoSinkException videoSink$VideoSinkException) {
    }

    @Override // defpackage.p8f
    public void l() {
    }

    @Override // defpackage.gg9
    public void o(Throwable th) {
        if (th != null) {
            th.getMessage();
        }
    }

    @Override // defpackage.p8f
    public void onFirstFrameRendered() {
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        if (!ws8Var.m()) {
            return new vj3(null);
        }
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        if (iK == 0) {
            return new vj3(null);
        }
        uj3 uj3VarE = null;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("contact")) {
                    try {
                        uj3VarE = uj3.e(ws8Var);
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                        uj3VarE = null;
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        return new vj3(uj3VarE);
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return ((Boolean) obj).booleanValue();
    }
}
