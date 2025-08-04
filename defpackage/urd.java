package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.a;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.messages.views.dialogs.FrgDlgPermissions;

/* loaded from: classes.dex */
public abstract class urd {
    public static boolean a;
    public static final kk9 b = new kk9();
    public static final String[] c = {"android.permission.READ_CONTACTS", "android.permission.GET_ACCOUNTS"};
    public static final String[] d = {"android.permission.READ_CONTACTS"};
    public static final String[] e = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static final String[] f = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};
    public static final String[] g = {"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"};
    public static SharedPreferences h;
    public static final /* synthetic */ int i = 0;

    public static void A(Context context, String[] strArr, int[] iArr) {
        if (Arrays.equals(strArr, c)) {
            SharedPreferences.Editor editorEdit = u(context).edit();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                editorEdit.putBoolean(strArr[i2], iArr[i2] == 0);
            }
            editorEdit.commit();
        }
    }

    public static final void B(k26 k26Var, View view) {
        Object kccVar;
        Object tag = view.getTag(wqb.oneme_theme_attach_listener);
        if ((tag instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag : null) == null) {
            View.OnAttachStateChangeListener gcfVar = new gcf(k26Var, view);
            view.setTag(wqb.oneme_theme_attach_listener, gcfVar);
            if (view.isAttachedToWindow()) {
                gcfVar.onViewAttachedToWindow(view);
            }
            view.addOnAttachStateChangeListener(gcfVar);
            return;
        }
        try {
            kccVar = view.getResources().getResourceName(view.getId());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (mcc.a(kccVar) != null) {
            kccVar = view.getClass().getName();
        }
        udd.T("ViewThemeUtils", "try to observe onThemeChanged more than once for " + ((String) kccVar), new Object[0]);
    }

    public static wib C(byte[] bArr) {
        int iS;
        yze yzeVar = new yze(bArr);
        if (yzeVar.c < 32) {
            return null;
        }
        yzeVar.H(0);
        if (yzeVar.h() != yzeVar.c() + 4 || yzeVar.h() != 1886614376 || (iS = rx.s(yzeVar.h())) > 1) {
            return null;
        }
        UUID uuid = new UUID(yzeVar.p(), yzeVar.p());
        if (iS == 1) {
            yzeVar.I(yzeVar.y() * 16);
        }
        int iY = yzeVar.y();
        if (iY != yzeVar.c()) {
            return null;
        }
        byte[] bArr2 = new byte[iY];
        yzeVar.g(0, bArr2, iY);
        return new wib(uuid, iS, bArr2);
    }

    public static byte[] D(UUID uuid, byte[] bArr) {
        wib wibVarC = C(bArr);
        if (wibVarC == null) {
            return null;
        }
        UUID uuid2 = wibVarC.a;
        if (uuid.equals(uuid2)) {
            return wibVarC.c;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(uuid2);
        new StringBuilder(strValueOf2.length() + strValueOf.length() + 33);
        return null;
    }

    public static void E(int i2, int i3, int i4, int i5, nv4 nv4Var) {
        int i6;
        int i7;
        if (i4 > i5) {
            i7 = (int) ((i5 / i4) * i2);
            i6 = i2;
        } else {
            i6 = (int) ((i4 / i5) * i3);
            i7 = i3;
        }
        nv4Var.b = i2;
        nv4Var.c = i3;
        nv4Var.d = i6;
        nv4Var.e = i7;
    }

    public static long H(yze yzeVar, int i2, int i3) {
        yzeVar.H(i2);
        if (yzeVar.c() < 5) {
            return -9223372036854775807L;
        }
        int iH = yzeVar.h();
        if ((8388608 & iH) != 0 || ((2096896 & iH) >> 8) != i3 || (iH & 32) == 0 || yzeVar.v() < 7 || yzeVar.c() < 7 || (yzeVar.v() & 16) != 16) {
            return -9223372036854775807L;
        }
        yzeVar.g(0, new byte[6], 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static void I(a aVar, String[] strArr, int i2) {
        try {
            aVar.requestPermissions(strArr, i2);
            L(u(aVar.e0()), strArr);
        } catch (Exception e2) {
            q0a q0aVar = at7.y0;
            if (q0aVar == null) {
                q0aVar = null;
            }
            q0aVar.getClass();
            udd.s("urd", "Can't request permission", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void J(uw6 uw6Var, String str, int i2, int i3, boolean z) {
        if (uw6Var.b.equals(str)) {
            List list = uw6Var.a;
            if (((yt0) ((fu0) list.get(i2)).get(i3)).w0 == z) {
                return;
            }
            yt0 yt0Var = (yt0) ((fu0) list.get(i2)).get(i3);
            vt0 vt0Var = new vt0(yt0Var.a, yt0Var.b, yt0Var.c);
            vt0Var.d = yt0Var.o;
            vt0Var.e = yt0Var.X;
            vt0Var.h = yt0Var.Z;
            vt0Var.f = yt0Var.Y;
            vt0Var.g = z;
            ((fu0) list.get(i2)).set(i3, new yt0(vt0Var));
        }
    }

    public static void K(m00 m00Var, long j, long j2, boolean z) {
        boolean zK = ete.K(m00Var);
        if ((m00Var.d == null && !zK) || z || j2 == 0) {
            return;
        }
        if (j2 - j <= CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS) {
            j = 0;
        }
        if (!zK) {
            k10 k10VarA = m00Var.c().a();
            k10VarA.j = j;
            k10VarA.b = (int) j2;
            k10VarA.f = false;
            m00Var.d = new n10(k10VarA);
            return;
        }
        k10 k10VarA2 = m00Var.b().d.d.a();
        k10VarA2.j = j;
        k10VarA2.b = (int) j2;
        k10VarA2.f = false;
        n10 n10Var = new n10(k10VarA2);
        m00 m00VarJ = m00Var.b().d.j();
        m00VarJ.d = n10Var;
        o10 o10VarA = m00VarJ.a();
        u00 u00VarA = m00Var.b().a();
        u00VarA.e = o10VarA;
        m00Var.r = new v00(u00VarA);
    }

    public static void L(SharedPreferences sharedPreferences, String[] strArr) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : strArr) {
            editorEdit.putBoolean(str + "_req", true);
        }
        editorEdit.apply();
    }

    public static final rf1 M(bgd bgdVar) {
        return new rf1(bgdVar.a, bgdVar.b, bgdVar.c, bgdVar.d, bgdVar.e, bgdVar.f);
    }

    public static void N(p10 p10Var, String str, of3 of3Var) {
        for (int i2 = 0; i2 < p10Var.b(); i2++) {
            o10 o10VarD = p10Var.d(i2);
            if (ete.w(str, o10VarD.q)) {
                m00 m00VarJ = o10VarD.j();
                of3Var.accept(m00VarJ);
                p10Var.e(i2, m00VarJ.a());
                return;
            }
            if (o10VarD.g()) {
                f10 f10Var = o10VarD.g;
                if (f10Var.a()) {
                    o10 o10Var = f10Var.g;
                    if (ete.w(str, o10Var.q)) {
                        m00 m00VarJ2 = o10Var.j();
                        of3Var.accept(m00VarJ2);
                        e10 e10Var = new e10();
                        e10Var.a = f10Var.a;
                        e10Var.b = f10Var.b;
                        e10Var.c = f10Var.c;
                        e10Var.d = f10Var.d;
                        e10Var.e = f10Var.e;
                        e10Var.f = f10Var.f;
                        e10Var.g = o10Var;
                        e10Var.h = f10Var.h;
                        e10Var.g = m00VarJ2.a();
                        m00 m00VarJ3 = o10VarD.j();
                        m00VarJ3.g = new f10(e10Var);
                        p10Var.e(i2, m00VarJ3.a());
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static void O(m00 m00Var, g10 g10Var, long j) {
        m00Var.i = g10Var;
        if (g10Var.b()) {
            m00Var.j = j;
        }
        if (g10Var == g10.a) {
            m00Var.k = 0.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void P(defpackage.vo8 r22, defpackage.p10 r23, defpackage.jj7 r24) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urd.P(vo8, p10, jj7):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001d, code lost:
    
        if (r7[r3] != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x001f, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Q(java.lang.String[] r6, int[] r7, java.lang.String[] r8) {
        /*
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L3:
            r3 = 1
            if (r2 >= r0) goto L26
            r4 = r8[r2]
            int r5 = r6.length
            if (r5 < r3) goto L25
            int r5 = r7.length
            if (r5 >= r3) goto Lf
            goto L25
        Lf:
            r3 = r1
        L10:
            int r5 = r6.length
            if (r3 >= r5) goto L25
            r5 = r6[r3]
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L22
            r3 = r7[r3]
            if (r3 != 0) goto L25
            int r2 = r2 + 1
            goto L3
        L22:
            int r3 = r3 + 1
            goto L10
        L25:
            return r1
        L26:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urd.Q(java.lang.String[], int[], java.lang.String[]):boolean");
    }

    public static boolean R(r5 r5Var, a aVar, String[] strArr, int[] iArr, String[] strArr2, int i2, int i3) {
        boolean z;
        if (Q(strArr, iArr, strArr2)) {
            udd.q("urd", "all permissions granted");
            return true;
        }
        int length = strArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                z = false;
                break;
            }
            String str = strArr2[i4];
            int i5 = Build.VERSION.SDK_INT;
            if ((i5 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? i5 >= 32 ? b8.a(r5Var, str) : i5 == 31 ? a8.b(r5Var, str) : z7.c(r5Var, str) : false) {
                z = true;
                break;
            }
            i4++;
        }
        if (z) {
            udd.q("urd", "some permissions denied");
            a06.H(0, r5Var, r5Var.getString(i3));
        } else {
            FrgDlgPermissions frgDlgPermissionsO1 = FrgDlgPermissions.o1(null, FrgDlgPermissions.K1, i2, FrgDlgPermissions.L1, true);
            if (aVar != null) {
                frgDlgPermissionsO1.l1(aVar.d0(), "ru.ok.messages.views.dialogs.FrgDlgPermissions");
            } else {
                frgDlgPermissionsO1.l1(r5Var.P(), "ru.ok.messages.views.dialogs.FrgDlgPermissions");
            }
            udd.q("urd", "some permissions denied forever");
        }
        return false;
    }

    public static boolean S(a aVar, String[] strArr, int[] iArr, String[] strArr2, int i2, int i3) {
        r5 r5Var = (r5) aVar.c0();
        return r5Var != null && R(r5Var, aVar, strArr, iArr, strArr2, i2, i3);
    }

    public static Object T(i26 i26Var, Object obj, Continuation continuation) {
        hu3 context = continuation.getContext();
        Object h07Var = context == bw4.a ? new h07(continuation) : new i07(context, continuation);
        ete.g(2, i26Var);
        return i26Var.invoke(obj, h07Var);
    }

    public static final void a(OutputStream outputStream, String str) throws IOException {
        for (int i2 = 0; i2 < str.length(); i2++) {
            outputStream.write(str.charAt(i2));
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static byte[] e(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static void f(long j, wr0 wr0Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        int i7;
        int i8;
        wr0 wr0Var2;
        long j2;
        int i9 = i2;
        int i10 = 0;
        int i11 = 1;
        if (!(i3 < i4)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i12 = i3; i12 < i4; i12++) {
            if (((uu0) arrayList.get(i12)).c() < i9) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        uu0 uu0Var = (uu0) arrayList.get(i3);
        uu0 uu0Var2 = (uu0) arrayList.get(i4 - 1);
        int i13 = -1;
        if (i9 == uu0Var.c()) {
            int iIntValue = ((Number) arrayList2.get(i3)).intValue();
            int i14 = i3 + 1;
            uu0 uu0Var3 = (uu0) arrayList.get(i14);
            i5 = i14;
            i6 = iIntValue;
            uu0Var = uu0Var3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (uu0Var.f(i9) == uu0Var2.f(i9)) {
            int iMin = Math.min(uu0Var.c(), uu0Var2.c());
            for (int i15 = i9; i15 < iMin && uu0Var.f(i15) == uu0Var2.f(i15); i15++) {
                i10++;
            }
            long j3 = 4;
            long j4 = (wr0Var.b / j3) + j + 2 + i10 + 1;
            wr0Var.x0(-i10);
            wr0Var.x0(i6);
            int i16 = i9 + i10;
            while (i9 < i16) {
                wr0Var.x0(uu0Var.f(i9) & 255);
                i9++;
            }
            if (i5 + 1 == i4) {
                if (i16 != ((uu0) arrayList.get(i5)).c()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                wr0Var.x0(((Number) arrayList2.get(i5)).intValue());
                return;
            } else {
                wr0 wr0Var3 = new wr0();
                wr0Var.x0(((int) ((wr0Var3.b / j3) + j4)) * (-1));
                f(j4, wr0Var3, i16, arrayList, i5, i4, arrayList2);
                wr0Var.t0(wr0Var3);
                return;
            }
        }
        for (int i17 = i5 + 1; i17 < i4; i17++) {
            if (((uu0) arrayList.get(i17 - 1)).f(i9) != ((uu0) arrayList.get(i17)).f(i9)) {
                i11++;
            }
        }
        long j5 = 4;
        long j6 = (i11 * 2) + (wr0Var.b / j5) + j + 2;
        wr0Var.x0(i11);
        wr0Var.x0(i6);
        for (int i18 = i5; i18 < i4; i18++) {
            int iF = ((uu0) arrayList.get(i18)).f(i9);
            if (i18 == i5 || iF != ((uu0) arrayList.get(i18 - 1)).f(i9)) {
                wr0Var.x0(iF & 255);
            }
        }
        wr0 wr0Var4 = new wr0();
        while (i5 < i4) {
            byte bF = ((uu0) arrayList.get(i5)).f(i9);
            int i19 = i5 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i4) {
                    i7 = i4;
                    break;
                } else {
                    if (bF != ((uu0) arrayList.get(i20)).f(i9)) {
                        i7 = i20;
                        break;
                    }
                    i20++;
                }
            }
            if (i19 == i7 && i9 + 1 == ((uu0) arrayList.get(i5)).c()) {
                wr0Var.x0(((Number) arrayList2.get(i5)).intValue());
                i8 = i7;
                wr0Var2 = wr0Var4;
                j2 = j5;
            } else {
                wr0Var.x0(((int) ((wr0Var4.b / j5) + j6)) * i13);
                i8 = i7;
                wr0Var2 = wr0Var4;
                j2 = j5;
                f(j6, wr0Var4, i9 + 1, arrayList, i5, i8, arrayList2);
            }
            wr0Var4 = wr0Var2;
            i5 = i8;
            j5 = j2;
            i13 = -1;
        }
        wr0Var.t0(wr0Var4);
    }

    public static boolean j(Context context, String[] strArr) {
        for (String str : strArr) {
            if (d8.d(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(Context context) {
        if (j(context, v())) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return j(context, new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        }
        return false;
    }

    public static final void l(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                jjd.d(th, th2);
            }
        }
    }

    public static int m(x6c x6cVar, o57 o57Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z) {
        if (aVar.w() == 0 || x6cVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(androidx.recyclerview.widget.a.M(view) - androidx.recyclerview.widget.a.M(view2)) + 1;
        }
        return Math.min(o57Var.n(), o57Var.c(view2) - o57Var.f(view));
    }

    public static int n(x6c x6cVar, o57 o57Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z, boolean z2) {
        if (aVar.w() == 0 || x6cVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (x6cVar.b() - Math.max(androidx.recyclerview.widget.a.M(view), androidx.recyclerview.widget.a.M(view2))) - 1) : Math.max(0, Math.min(androidx.recyclerview.widget.a.M(view), androidx.recyclerview.widget.a.M(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(o57Var.c(view2) - o57Var.f(view)) / (Math.abs(androidx.recyclerview.widget.a.M(view) - androidx.recyclerview.widget.a.M(view2)) + 1))) + (o57Var.m() - o57Var.f(view)));
        }
        return iMax;
    }

    public static int o(x6c x6cVar, o57 o57Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z) {
        if (aVar.w() == 0 || x6cVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return x6cVar.b();
        }
        return (int) (((o57Var.c(view2) - o57Var.f(view)) / (Math.abs(androidx.recyclerview.widget.a.M(view) - androidx.recyclerview.widget.a.M(view2)) + 1)) * x6cVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation p(i26 i26Var, Object obj, Continuation continuation) {
        if (i26Var instanceof bh0) {
            return ((bh0) i26Var).n(obj, continuation);
        }
        hu3 context = continuation.getContext();
        return context == bw4.a ? new f07(i26Var, obj, continuation) : new g07(continuation, context, i26Var, obj);
    }

    public static synchronized void q() {
        if (!a) {
            kjd.D("static-webp");
            a = true;
        }
    }

    public static fu3 r(fu3 fu3Var, gu3 gu3Var) {
        if (hhd.f(fu3Var.getKey(), gu3Var)) {
            return fu3Var;
        }
        return null;
    }

    public static Drawable t(Context context, TypedArray typedArray, int i2) {
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    public static SharedPreferences u(Context context) {
        if (h == null) {
            h = context.getSharedPreferences("permissions_prefs", 0);
        }
        return h;
    }

    public static String[] v() {
        if (Build.VERSION.SDK_INT >= 33) {
            return g;
        }
        knc.a.getClass();
        return jnc.c;
    }

    public static pgc w(z66 z66Var) {
        if (z66Var.p == null) {
            z66Var.p = new pgc();
        }
        return z66Var.p;
    }

    public static fja x(TypedArray typedArray, int i2) {
        switch (typedArray.getInt(i2, -2)) {
            case -1:
                return null;
            case 0:
                return jlc.m;
            case 1:
                return jlc.l;
            case 2:
                return jlc.j;
            case 3:
                return jlc.k;
            case 4:
                return jlc.f;
            case 5:
                return jlc.h;
            case 6:
                return jlc.g;
            case 7:
                return jlc.n;
            case 8:
                return jlc.i;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static Continuation y(Continuation continuation) {
        er3 er3Var = continuation instanceof er3 ? (er3) continuation : null;
        if (er3Var != null && (continuation = er3Var.c) == null) {
            fr3 fr3Var = (fr3) er3Var.getContext().get(cqc.c);
            if (fr3Var == null || (continuation = fr3Var.interceptContinuation(er3Var)) == null) {
                continuation = er3Var;
            }
            er3Var.c = continuation;
        }
        return continuation;
    }

    public static hu3 z(fu3 fu3Var, gu3 gu3Var) {
        return hhd.f(fu3Var.getKey(), gu3Var) ? bw4.a : fu3Var;
    }

    public abstract void F(j1 j1Var, j1 j1Var2);

    public abstract void G(j1 j1Var, Thread thread);

    public abstract boolean c(Object obj, Object obj2);

    public abstract boolean d(Object obj, Object obj2);

    public abstract boolean g(l1 l1Var, w0 w0Var, w0 w0Var2);

    public abstract boolean h(l1 l1Var, Object obj, Object obj2);

    public abstract boolean i(l1 l1Var, j1 j1Var, j1 j1Var2);

    public Object s(Object obj, Object obj2) {
        return null;
    }
}
