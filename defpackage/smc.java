package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;
import org.apache.http.HttpHost;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class smc implements j26, dld, i13, s1e, i75, x89, nbc, dg9 {
    public static smc w0;
    public final /* synthetic */ int a;
    public static final smc b = new smc(1);
    public static final smc c = new smc(2);
    public static final smc o = new smc(3);
    public static final smc X = new smc(3);
    public static final smc Y = new smc(4);
    public static final smc Z = new smc(5);

    public /* synthetic */ smc(int i) {
        this.a = i;
    }

    public static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        int i4 = 0;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 32) != 0 ? false : z3;
        boolean z8 = (i3 & 64) != 0 ? false : z4;
        int iCharCount = i5;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i6 = 32;
            int i7 = 43;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z8) || h0e.S(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !k(iCharCount, length, str)))) || (iCodePointAt == 43 && z7)))) {
                wr0 wr0Var = new wr0();
                wr0Var.z0(i5, iCharCount, str);
                wr0 wr0Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i7 && z7) {
                            String str3 = z5 ? "+" : "%2B";
                            wr0Var.z0(i4, str3.length(), str3);
                        } else {
                            if (iCodePointAt2 >= i6 && iCodePointAt2 != 127) {
                                if ((iCodePointAt2 < 128 || z8) && !h0e.S(str2, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z5 && (!z6 || k(iCharCount, length, str))))) {
                                    wr0Var.B0(iCodePointAt2);
                                }
                            }
                            if (wr0Var2 == null) {
                                wr0Var2 = new wr0();
                            }
                            wr0Var2.B0(iCodePointAt2);
                            while (!wr0Var2.B()) {
                                byte b2 = wr0Var2.readByte();
                                wr0Var.u0(37);
                                char[] cArr = sm6.j;
                                wr0Var.u0(cArr[((b2 & 255) >> 4) & 15]);
                                wr0Var.u0(cArr[b2 & 15]);
                            }
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i4 = 0;
                    i6 = 32;
                    i7 = 43;
                }
                return wr0Var.p0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i5, length);
    }

    public static LinearLayout h(Context context, Collection collection, u16 u16Var) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            pq3 pq3Var = (pq3) it.next();
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setOnClickListener(new ub(u16Var, 23, pq3Var));
            Integer num = pq3Var.d;
            s59 s59Var = km4.y0;
            Continuation continuation = null;
            if (num != null) {
                int iIntValue = num.intValue();
                ImageView imageView = new ImageView(frameLayout.getContext());
                imageView.setImageResource(iIntValue);
                Integer num2 = pq3Var.e;
                if (num2 != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).i(num2.intValue())));
                }
                float f = 24;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 8388627;
                layoutParams.setMarginStart(a24.X(4 * dh4.c().getDisplayMetrics().density));
                frameLayout.addView(imageView, layoutParams);
                urd.B(new c3(pq3Var, imageView, continuation, 10), frameLayout);
            }
            TextView textView = new TextView(frameLayout.getContext());
            nte.k.b(textView, yq4.b);
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextColor(s59Var.r(textView).getText().e);
            textView.setText(pq3Var.b.a(textView.getContext()));
            Integer num3 = pq3Var.c;
            if (num3 != null) {
                textView.setTextColor(s59Var.r(textView).i(num3.intValue()));
            }
            urd.B(new z9((Object) pq3Var, continuation, 8, false), textView);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 8388627;
            layoutParams2.setMarginStart(a24.X((pq3Var.d != null ? 44 : 4) * dh4.c().getDisplayMetrics().density));
            layoutParams2.setMarginEnd(a24.X(4 * dh4.c().getDisplayMetrics().density));
            float f2 = 12;
            layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
            layoutParams2.bottomMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
            frameLayout.addView(textView, layoutParams2);
            linearLayout.addView(frameLayout, -1, -2);
        }
        return linearLayout;
    }

    public static int i(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3213448) {
            if (iHashCode == 99617003 && str.equals("https")) {
                return 443;
            }
        } else if (str.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
            return 80;
        }
        return -1;
    }

    public static smc j() {
        if (w0 == null) {
            w0 = new smc(16);
        }
        return w0;
    }

    public static boolean k(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && nze.q(str.charAt(i + 1)) != -1 && nze.q(str.charAt(i3)) != -1;
    }

    public static String l(int i, String str, int i2, int i3, boolean z) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                wr0 wr0Var = new wr0();
                wr0Var.z0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = nze.q(str.charAt(iCharCount + 1));
                        int iQ2 = nze.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            wr0Var.B0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            wr0Var.u0((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        wr0Var.u0(32);
                        iCharCount++;
                    } else {
                        wr0Var.B0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return wr0Var.p0();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static void m(Context context, Uri uri, fca fcaVar, uy1 uy1Var, int i) {
        int i2 = MainActivity.e1;
        if ((i & 2) != 0) {
            uri = null;
        }
        if ((i & 4) != 0) {
            fcaVar = null;
        }
        u16 xz6Var = uy1Var;
        if ((i & 8) != 0) {
            xz6Var = new xz6(9);
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.putExtra("deep_link", uri != null ? uri : null);
        intent.putExtra("snackbar", fcaVar);
        xz6Var.invoke(intent);
        context.startActivity(intent);
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iZ = h0e.Z(str, '&', i, false, 4);
            if (iZ == -1) {
                iZ = str.length();
            }
            int iZ2 = h0e.Z(str, '=', i, false, 4);
            if (iZ2 == -1 || iZ2 > iZ) {
                arrayList.add(str.substring(i, iZ));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iZ2));
                arrayList.add(str.substring(iZ2 + 1, iZ));
            }
            i = iZ + 1;
        }
        return arrayList;
    }

    public static uxb o(int i) {
        Object next;
        pz4 pz4Var = uxb.D0;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((uxb) next).ordinal() == i) {
                break;
            }
        }
        return (uxb) next;
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public bpe mo130B(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        f3f f3fVarA;
        switch (this.a) {
            case 1:
                return ((nbe) ((mbe) y93.g.getValue())).a();
            default:
                hm4 hm4Var = (hm4) obj;
                zl4 zl4Var = hm4Var.a;
                yl4 yl4Var = new yl4(zl4Var.a, zl4Var.b);
                l10 l10Var = hm4Var.e;
                if (l10Var == null) {
                    f3fVarA = null;
                } else {
                    l10 l10Var2 = new l10(1);
                    l10Var2.a = l10Var.a;
                    l10Var2.c = l10Var.c;
                    l10Var2.b = l10Var.b;
                    l10Var2.d = l10Var.d;
                    f3fVarA = l10Var2.a();
                }
                f3f f3fVar = f3fVarA;
                return new fm4(yl4Var, hm4Var.b, hm4Var.c, hm4Var.d, f3fVar);
        }
    }

    @Override // defpackage.s1e
    public boolean b(xu5 xu5Var) {
        String str = xu5Var.n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.dg9
    public boolean c(String str) {
        System.loadLibrary(str);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // defpackage.s1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.u1e d(defpackage.xu5 r13) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smc.d(xu5):u1e");
    }

    @Override // defpackage.s1e
    public int e(xu5 xu5Var) {
        String str = xu5Var.n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(rf0.h("Unsupported MIME type: ", str));
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        switch (this.a) {
            case 13:
                return Integer.valueOf(jjd.I(ws8Var));
            default:
                int iK = jjd.K(ws8Var);
                ym8 ym8VarH = null;
                if (iK == 0) {
                    return null;
                }
                long jW0 = 0;
                for (int i = 0; i < iK; i++) {
                    String strZ0 = ws8Var.z0();
                    strZ0.getClass();
                    if (strZ0.equals(ApiProtocol.PARAM_CHAT_ID)) {
                        jW0 = ws8Var.w0();
                    } else if (strZ0.equals("message")) {
                        ym8VarH = hhd.H(ws8Var);
                    } else {
                        ws8Var.z();
                    }
                }
                return new b61(jW0, ym8VarH);
        }
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        ((Bitmap) obj).recycle();
    }

    public int p(Context context, String str) {
        return gr4.a(context, str);
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        if (!ws8Var.m()) {
            return null;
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
            return null;
        }
        String strM2 = null;
        String strM3 = null;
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
                if (strM.equals("url")) {
                    try {
                        strM2 = jjd.M(ws8Var);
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
                        strM2 = null;
                    }
                } else if (strM.equals("query_id")) {
                    try {
                        strM3 = jjd.M(ws8Var);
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
                        strM3 = null;
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th5) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th5);
                        Iterator it5 = uzc.a.iterator();
                        while (it5.hasNext()) {
                            ((ny9) it5.next()).getClass();
                            ny9.a(th5);
                        }
                        int iT5 = hr1.t(m4b.a);
                        if (iT5 != 0) {
                            if (iT5 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th5;
                        }
                    }
                }
            }
        }
        return new dkf(strM2, strM3);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009a A[Catch: all -> 0x0037, TryCatch #4 {, blocks: (B:9:0x0027, B:11:0x0033, B:48:0x00a3, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:39:0x0080, B:40:0x0088, B:38:0x0072, B:43:0x008d, B:46:0x0090, B:47:0x009a, B:17:0x003f), top: B:132:0x0027, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int r(android.content.Context r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smc.r(android.content.Context, java.lang.String, boolean):int");
    }

    @Override // defpackage.i75
    public void w() {
        throw new UnsupportedOperationException();
    }
}
