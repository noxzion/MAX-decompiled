package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.work.impl.WorkDatabase;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutCancellationException;
import org.apache.http.HttpHost;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class ez3 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Object c = new Object();
    public static final t3e d = new t3e();
    public static eg9 e;

    public static void A(String str) {
        synchronized (c) {
            c(str, null);
        }
    }

    public static void B(String str, Throwable th) {
        synchronized (c) {
            c(str, th);
        }
    }

    public static final Object C(pj5 pj5Var, rj5 rj5Var, Continuation continuation) throws Throwable {
        if (rj5Var instanceof sie) {
            throw ((sie) rj5Var).a;
        }
        Object objC = pj5Var.c(rj5Var, continuation);
        return objC == pu3.a ? objC : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D(defpackage.pj5 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.em5
            if (r0 == 0) goto L13
            r0 = r6
            em5 r0 = (defpackage.em5) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            em5 r0 = new em5
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            bm5 r5 = r0.X
            l7c r0 = r0.o
            defpackage.wx3.H(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
            goto L5e
        L2b:
            r6 = move-exception
            goto L5a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.wx3.H(r6)
            l7c r6 = new l7c
            r6.<init>()
            kotlinx.coroutines.internal.Symbol r2 = defpackage.wr9.a
            r6.a = r2
            bm5 r2 = new bm5
            r4 = 0
            r2.<init>(r6, r4)
            r0.o = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r0.X = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r0.Z = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            if (r5 != r1) goto L54
            goto L64
        L54:
            r0 = r6
            goto L5e
        L56:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L5a:
            java.lang.Object r1 = r6.a
            if (r1 != r5) goto L6d
        L5e:
            java.lang.Object r1 = r0.a
            kotlinx.coroutines.internal.Symbol r5 = defpackage.wr9.a
            if (r1 == r5) goto L65
        L64:
            return r1
        L65:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element"
            r5.<init>(r6)
            throw r5
        L6d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.D(pj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object E(defpackage.zqd r5, defpackage.km5 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.fm5
            if (r0 == 0) goto L13
            r0 = r7
            fm5 r0 = (defpackage.fm5) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            fm5 r0 = new fm5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            dm5 r5 = r0.Y
            l7c r6 = r0.X
            i26 r0 = r0.o
            defpackage.wx3.H(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
            goto L64
        L2d:
            r7 = move-exception
            goto L60
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            defpackage.wx3.H(r7)
            l7c r7 = new l7c
            r7.<init>()
            kotlinx.coroutines.internal.Symbol r2 = defpackage.wr9.a
            r7.a = r2
            dm5 r2 = new dm5
            r4 = 0
            r2.<init>(r6, r7, r4)
            r0.o = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.X = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.Y = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.w0 = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r5 != r1) goto L58
            goto L6a
        L58:
            r0 = r6
            r6 = r7
            goto L64
        L5b:
            r5 = move-exception
            r0 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L60:
            java.lang.Object r1 = r7.a
            if (r1 != r5) goto L7f
        L64:
            java.lang.Object r1 = r6.a
            kotlinx.coroutines.internal.Symbol r5 = defpackage.wr9.a
            if (r1 == r5) goto L6b
        L6a:
            return r1
        L6b:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.E(zqd, km5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(defpackage.pj5 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.hm5
            if (r0 == 0) goto L13
            r0 = r6
            hm5 r0 = (defpackage.hm5) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            hm5 r0 = new hm5
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            bm5 r5 = r0.X
            l7c r0 = r0.o
            defpackage.wx3.H(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
            goto L5a
        L2b:
            r6 = move-exception
            goto L56
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.wx3.H(r6)
            l7c r6 = new l7c
            r6.<init>()
            bm5 r2 = new bm5
            r4 = 1
            r2.<init>(r6, r4)
            r0.o = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            r0.X = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            r0.Z = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L52
            if (r5 != r1) goto L50
            goto L5c
        L50:
            r0 = r6
            goto L5a
        L52:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L56:
            java.lang.Object r1 = r6.a
            if (r1 != r5) goto L5d
        L5a:
            java.lang.Object r1 = r0.a
        L5c:
            return r1
        L5d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.F(pj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object G(defpackage.t0c r5, defpackage.m6f r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.im5
            if (r0 == 0) goto L13
            r0 = r7
            im5 r0 = (defpackage.im5) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            im5 r0 = new im5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            dm5 r5 = r0.X
            l7c r6 = r0.o
            defpackage.wx3.H(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
            goto L5e
        L2b:
            r7 = move-exception
            goto L5a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.wx3.H(r7)
            l7c r7 = new l7c
            r7.<init>()
            dm5 r2 = new dm5
            r4 = 1
            r2.<init>(r6, r7, r4)
            r0.o = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            r0.X = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            r0.Z = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            zqd r5 = r5.a     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L58
            if (r5 != r1) goto L52
            goto L60
        L52:
            r6 = r7
            goto L5e
        L54:
            r6 = r7
            r7 = r5
            r5 = r2
            goto L5a
        L58:
            r5 = move-exception
            goto L54
        L5a:
            java.lang.Object r0 = r7.a
            if (r0 != r5) goto L61
        L5e:
            java.lang.Object r1 = r6.a
        L60:
            return r1
        L61:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.G(t0c, m6f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ik5 H(pj5 pj5Var, i26 i26Var) {
        int i = am5.a;
        return new ik5(new ck5(pj5Var, i26Var, 4), 1);
    }

    public static pj5 I(pj5 pj5Var) {
        int i = am5.a;
        if (i > 0) {
            return i == 1 ? new ik5(pj5Var, 1) : new u02(i, -2, 1, bw4.a, pj5Var);
        }
        throw new IllegalArgumentException(wn6.h(i, "Expected positive concurrency level, but had ").toString());
    }

    public static final pj5 J(pj5 pj5Var, hu3 hu3Var) {
        if (hu3Var.get(xhd.c) == null) {
            return hu3Var.equals(bw4.a) ? pj5Var : pj5Var instanceof g36 ? fja.f((g36) pj5Var, hu3Var, 0, 0, 6) : new x02(0, 0, 12, hu3Var, pj5Var);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + hu3Var).toString());
    }

    public static String K(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i2)) != -1) {
            sb.append(str.substring(i2, iIndexOf));
            sb.append(objArr[i]);
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append(str.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String L(Throwable th) {
        boolean z;
        if (th == null) {
            return null;
        }
        synchronized (c) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    z = false;
                    break;
                }
                try {
                    if (cause instanceof UnknownHostException) {
                        z = true;
                        break;
                    }
                    cause = cause.getCause();
                } finally {
                }
            }
            if (z) {
                return "UnknownHostException (no network)";
            }
            return Log.getStackTraceString(th).trim().replace("\t", "    ");
        }
    }

    public static void M(String str) {
        synchronized (c) {
            c(str, null);
        }
    }

    public static final qod N(pj5 pj5Var, ou3 ou3Var) {
        return xs7.E(ou3Var, null, null, new wk5(pj5Var, null), 3);
    }

    public static t97 O(int i, s16 s16Var) {
        int i2 = y97.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 == 1) {
            return new r7e(s16Var);
        }
        s59 s59Var = s59.X;
        if (i2 == 2) {
            mjc mjcVar = new mjc();
            mjcVar.a = s16Var;
            mjcVar.b = s59Var;
            return mjcVar;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ave aveVar = new ave();
        aveVar.a = s16Var;
        aveVar.b = s59Var;
        return aveVar;
    }

    public static final b12 P(pj5 pj5Var, i26 i26Var) {
        int i = am5.a;
        return h0(pj5Var, new zl5(i26Var, (Continuation) null, 0));
    }

    public static final q02 Q(pj5... pj5VarArr) {
        int i = am5.a;
        return new q02(pj5VarArr.length == 0 ? hw4.a : new ds(0, pj5VarArr), bw4.a, -2, 1, 1);
    }

    public static mj0 R(String str) {
        return new mj0(sl.a(str));
    }

    public static final boolean S(String str) {
        return (str.equals(HttpGet.METHOD_NAME) || str.equals(HttpHead.METHOD_NAME)) ? false : true;
    }

    public static final String T(Long l) {
        if (l.longValue() > 0) {
            return String.format(Locale.ENGLISH, "%d [%tF %tT %tL]", Arrays.copyOf(new Object[]{l, l, l, l}, 4));
        }
        return l + "ms";
    }

    public static final gze U(ws8 ws8Var) {
        int iK;
        String strM;
        String string;
        String string2;
        eze ezeVar = new eze();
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
                try {
                    String str = strM + "=";
                    switch (strM.hashCode()) {
                        case -2099474505:
                            if (strM.equals("DIALOGS_LED")) {
                                int iV0 = ws8Var.v0();
                                Integer numValueOf = Integer.valueOf(iV0);
                                StringBuilder sb = new StringBuilder();
                                sb.append((Object) str);
                                sb.append(iV0);
                                string = sb.toString();
                                ezeVar.j = numValueOf;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -1972016425:
                            if (strM.equals("INCOMING_CALL")) {
                                String strZ0 = ws8Var.z0();
                                string2 = ((Object) str) + strZ0;
                                ezeVar.p = sxe.d(strZ0);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -1965172674:
                            if (strM.equals("DIALOGS_PUSH_SOUND")) {
                                String strZ02 = ws8Var.z0();
                                string2 = ((Object) str) + strZ02;
                                ezeVar.f = strZ02;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -1917056995:
                            if (strM.equals("SEARCH_BY_PHONE")) {
                                String strM2 = jjd.M(ws8Var);
                                string2 = ((Object) str) + strM2;
                                ezeVar.v = sxe.d(strM2);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -952000630:
                            if (strM.equals("PUSH_SOUND")) {
                                String strZ03 = ws8Var.z0();
                                string2 = ((Object) str) + strZ03;
                                ezeVar.e = strZ03;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -747186863:
                            if (strM.equals("SUGGEST_STICKERS")) {
                                String strM3 = jjd.M(ws8Var);
                                string2 = ((Object) str) + strM3;
                                ezeVar.s = sxe.e(strM3);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -694542025:
                            if (strM.equals("PUSH_NEW_CONTACTS")) {
                                boolean zU0 = ws8Var.u0();
                                Boolean boolValueOf = Boolean.valueOf(zU0);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) str);
                                sb2.append(zU0);
                                string = sb2.toString();
                                ezeVar.a = boolValueOf;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -658898441:
                            if (strM.equals("DIALOGS_VIBR")) {
                                boolean zU02 = ws8Var.u0();
                                Boolean boolValueOf2 = Boolean.valueOf(zU02);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append((Object) str);
                                sb3.append(zU02);
                                string = sb3.toString();
                                ezeVar.m = boolValueOf2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -389923664:
                            if (strM.equals("DONT_DISTURB_UNTIL")) {
                                long jW0 = ws8Var.w0();
                                Long lValueOf = Long.valueOf(jW0);
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append((Object) str);
                                sb4.append(jW0);
                                string2 = sb4.toString();
                                ezeVar.b = lValueOf;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case -248197113:
                            if (strM.equals("CHATS_VIBR")) {
                                boolean zU03 = ws8Var.u0();
                                Boolean boolValueOf3 = Boolean.valueOf(zU03);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append((Object) str);
                                sb5.append(zU03);
                                string = sb5.toString();
                                ezeVar.n = boolValueOf3;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 75243:
                            if (strM.equals("LED")) {
                                int iV02 = ws8Var.v0();
                                Integer numValueOf2 = Integer.valueOf(iV02);
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append((Object) str);
                                sb6.append(iV02);
                                string = sb6.toString();
                                ezeVar.i = numValueOf2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 2634307:
                            if (strM.equals("VIBR")) {
                                boolean zU04 = ws8Var.u0();
                                Boolean boolValueOf4 = Boolean.valueOf(zU04);
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append((Object) str);
                                sb7.append(zU04);
                                string = sb7.toString();
                                ezeVar.l = boolValueOf4;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 130531239:
                            if (strM.equals("CHATS_LED")) {
                                int iV03 = ws8Var.v0();
                                Integer numValueOf3 = Integer.valueOf(iV03);
                                StringBuilder sb8 = new StringBuilder();
                                sb8.append((Object) str);
                                sb8.append(iV03);
                                string = sb8.toString();
                                ezeVar.k = numValueOf3;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 136965804:
                            if (strM.equals("CHATS_PUSH_NOTIFICATION")) {
                                String strZ04 = ws8Var.z0();
                                string2 = ((Object) str) + strZ04;
                                ezeVar.d = strZ04;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 640193528:
                            if (strM.equals("INACTIVE_TTL")) {
                                String strM4 = jjd.M(ws8Var);
                                string2 = ((Object) str) + strM4;
                                fze fzeVar = fze.TTL_6M;
                                if (strM4 != null) {
                                    switch (strM4) {
                                        case "1M":
                                            fzeVar = fze.TTL_1M;
                                            break;
                                        case "3M":
                                            fzeVar = fze.TTL_3M;
                                            break;
                                    }
                                }
                                ezeVar.q = fzeVar;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 836229259:
                            if (strM.equals("AUDIO_TRANSCRIPTION_ENABLED")) {
                                boolean zE = jjd.E(ws8Var);
                                Boolean boolValueOf5 = Boolean.valueOf(zE);
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append((Object) str);
                                sb9.append(zE);
                                string = sb9.toString();
                                ezeVar.t = boolValueOf5;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 1633771469:
                            if (strM.equals("CHATS_INVITE")) {
                                String strZ05 = ws8Var.z0();
                                string2 = ((Object) str) + strZ05;
                                ezeVar.o = sxe.d(strZ05);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 1684923157:
                            if (strM.equals("SAFE_MODE")) {
                                boolean zE2 = jjd.E(ws8Var);
                                StringBuilder sb10 = new StringBuilder();
                                sb10.append((Object) str);
                                sb10.append(zE2);
                                string2 = sb10.toString();
                                ezeVar.u = Boolean.valueOf(zE2);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 1911151182:
                            if (strM.equals("CHATS_PUSH_SOUND")) {
                                String strZ06 = ws8Var.z0();
                                string2 = ((Object) str) + strZ06;
                                ezeVar.g = strZ06;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 1950966460:
                            if (strM.equals("DIALOGS_PUSH_NOTIFICATION")) {
                                String strZ07 = ws8Var.z0();
                                string2 = ((Object) str) + strZ07;
                                ezeVar.c = strZ07;
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 1958389377:
                            if (strM.equals("M_CALL_PUSH_NOTIFICATION")) {
                                String strM5 = jjd.M(ws8Var);
                                string2 = ((Object) str) + strM5;
                                ezeVar.r = sxe.c(strM5);
                                string = string2;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        case 2130809258:
                            if (strM.equals("HIDDEN")) {
                                boolean zU05 = ws8Var.u0();
                                Boolean boolValueOf6 = Boolean.valueOf(zU05);
                                StringBuilder sb11 = new StringBuilder();
                                sb11.append((Object) str);
                                sb11.append(zU05);
                                string = sb11.toString();
                                ezeVar.h = boolValueOf6;
                                break;
                            } else {
                                ws8Var.z();
                                string = ((Object) str) + "skip!";
                                break;
                            }
                        default:
                            ws8Var.z();
                            string = ((Object) str) + "skip!";
                            break;
                    }
                    udd.q("ConfigurationUserSettingsParsing", string);
                } catch (Throwable th3) {
                    try {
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
        return new gze(ezeVar);
    }

    public static final j02 V(i02 i02Var) {
        return new j02(i02Var, false);
    }

    public static final bc W(djc djcVar, long j, i26 i26Var) {
        if (j <= 0) {
            throw new IllegalArgumentException(us8.i(j, "Expected positive amount of retries, but had ").toString());
        }
        return new bc(djcVar, 18, new ll5(j, i26Var, null));
    }

    public static final Map X(ws8 ws8Var) {
        int iA = ws8Var.n().a();
        iw4 iw4Var = iw4.a;
        if (iA != 8) {
            ws8Var.z();
            return iw4Var;
        }
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return iw4Var;
        }
        yr yrVar = new yr(iK);
        for (int i = 0; i < iK; i++) {
            String strM = jjd.M(ws8Var);
            if (strM != null) {
                yrVar.put(strM, Y(ws8Var));
            } else {
                ws8Var.z();
            }
        }
        return yrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static final Object Y(ws8 ws8Var) {
        int iA = ws8Var.n().a();
        Object objValueOf = 0;
        objValueOf = 0;
        switch (iA == 0 ? -1 : wa3.$EnumSwitchMapping$0[hr1.t(iA)]) {
            case 1:
                byte b2 = ws8Var.readByte();
                if (b2 == -64) {
                    return jue.a;
                }
                throw ws8.r0("Nil", b2);
            case 2:
                return Boolean.valueOf(jjd.E(ws8Var));
            case 3:
                if (ws8Var.n().a() == 3) {
                    objValueOf = Long.valueOf(ws8Var.w0());
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            case 4:
                return jjd.H(ws8Var, null);
            case 5:
                return jjd.N(ws8Var, null);
            case 6:
                if (ws8Var.n().a() == 7) {
                    objValueOf = new ArrayList();
                    int iS0 = ws8Var.s0();
                    for (int i = 0; i < iS0; i++) {
                        objValueOf.add(Y(ws8Var));
                    }
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            case 7:
                return X(ws8Var);
            default:
                ws8Var.z();
                return null;
        }
        return objValueOf;
    }

    public static void Z(View view, lw7 lw7Var) {
        zs4 zs4Var = lw7Var.a.b;
        if (zs4Var == null || !zs4Var.a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = eaf.a;
            fI += t9f.i((View) parent);
        }
        kw7 kw7Var = lw7Var.a;
        if (kw7Var.m != fI) {
            kw7Var.m = fI;
            lw7Var.q();
        }
    }

    public static final int a(ez3 ez3Var, XmlPullParser xmlPullParser, String str) {
        ez3Var.getClass();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public static final Object a0(yje yjeVar, i26 i26Var) throws Throwable {
        Object r73Var;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        lp.t(yjeVar, true, new ej4(0, ek8.z(yjeVar.uCont.getContext()).invokeOnTimeout(yjeVar.a, yjeVar, yjeVar.getContext())));
        try {
            if (i26Var instanceof bh0) {
                ete.g(2, i26Var);
                r73Var = i26Var.invoke(yjeVar, yjeVar);
            } else {
                r73Var = urd.T(i26Var, yjeVar, yjeVar);
            }
        } catch (Throwable th) {
            r73Var = new r73(th, false);
        }
        pu3 pu3Var = pu3.a;
        if (r73Var == pu3Var || (objMakeCompletingOnce$kotlinx_coroutines_core = yjeVar.makeCompletingOnce$kotlinx_coroutines_core(r73Var)) == j47.b) {
            return pu3Var;
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof r73) {
            Throwable th2 = ((r73) objMakeCompletingOnce$kotlinx_coroutines_core).a;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).a != yjeVar) {
                throw th2;
            }
            if (r73Var instanceof r73) {
                throw ((r73) r73Var).a;
            }
        } else {
            r73Var = j47.a(objMakeCompletingOnce$kotlinx_coroutines_core);
        }
        return r73Var;
    }

    public static final boolean b(int i, ez3 ez3Var) {
        ez3Var.getClass();
        return i != -1;
    }

    public static String b0(o10 o10Var) {
        int i = 5;
        while (true) {
            j10 j10Var = o10Var.a;
            int i2 = j10Var == null ? -1 : vbd.$EnumSwitchMapping$0[j10Var.ordinal()];
            if (i2 == 1) {
                return o10Var.b.a();
            }
            if (i2 == 2) {
                return o10Var.d.d;
            }
            if (i2 != 3) {
                return null;
            }
            f10 f10Var = o10Var.g;
            a10 a10Var = f10Var.f;
            if (a10Var != null) {
                if (a10Var != null) {
                    return a10Var.a();
                }
                return null;
            }
            if (!f10Var.a() || i < 0 || (o10Var = f10Var.g) == null) {
                return null;
            }
            i--;
        }
    }

    public static void c(String str, Throwable th) {
        String strL = L(th);
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        strL.replace("\n", "\n  ");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c0(defpackage.ik5 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.jm5
            if (r0 == 0) goto L13
            r0 = r6
            jm5 r0 = (defpackage.jm5) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            jm5 r0 = new jm5
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            bm5 r5 = r0.X
            l7c r0 = r0.o
            defpackage.wx3.H(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
            goto L5e
        L2b:
            r6 = move-exception
            goto L5a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.wx3.H(r6)
            l7c r6 = new l7c
            r6.<init>()
            kotlinx.coroutines.internal.Symbol r2 = defpackage.wr9.a
            r6.a = r2
            bm5 r2 = new bm5
            r4 = 2
            r2.<init>(r6, r4)
            r0.o = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r0.X = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            r0.Z = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
            if (r5 != r1) goto L54
            goto L66
        L54:
            r0 = r6
            goto L5e
        L56:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L5a:
            java.lang.Object r1 = r6.a
            if (r1 != r5) goto L67
        L5e:
            java.lang.Object r5 = r0.a
            kotlinx.coroutines.internal.Symbol r6 = defpackage.wr9.a
            if (r5 != r6) goto L65
            r5 = 0
        L65:
            r1 = r5
        L66:
            return r1
        L67:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.c0(ik5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Uri d(String str) {
        if (str.length() == 0) {
            return null;
        }
        return (p0e.Q(str, "file:", true) || p0e.Q(str, HttpHost.DEFAULT_SCHEME_NAME, true) || p0e.Q(str, "content", true) || p0e.Q(str, "android.resource", true) || p0e.Q(str, "res:/", true)) ? Uri.parse(str) : Uri.parse("file:".concat(str));
    }

    public static final t0c d0(pj5 pj5Var, ou3 ou3Var, vcd vcdVar, Object obj) {
        v2b v2bVarL = xy6.l(pj5Var);
        grd grdVarA = hrd.a(obj);
        xs7.D(ou3Var, (hu3) v2bVarL.c, hhd.f(vcdVar, ucd.a) ? ru3.a : ru3.o, new mm5(vcdVar, (pj5) v2bVarL.b, grdVarA, obj, null));
        return new t0c(grdVarA);
    }

    public static final pj5 e(pj5 pj5Var, int i, int i2) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(wn6.h(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i == -1 && i2 != 1) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == -1) {
            i2 = 2;
            i = 0;
        }
        int i3 = i;
        int i4 = i2;
        return pj5Var instanceof g36 ? fja.f((g36) pj5Var, null, i3, i4, 1) : new x02(i3, i4, 2, null, pj5Var);
    }

    public static final nl5 e0(pj5 pj5Var, int i) {
        if (i > 0) {
            return new nl5(pj5Var, i, 1);
        }
        throw new IllegalArgumentException(rf0.f(i, "Requested element count ", " should be positive").toString());
    }

    public static /* synthetic */ pj5 f(pj5 pj5Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        return e(pj5Var, i, 1);
    }

    public static void f0(ps1 ps1Var, ArrayList arrayList) {
        if (ps1Var instanceof qs1) {
            Iterator it = ((qs1) ps1Var).a.iterator();
            while (it.hasNext()) {
                f0((ps1) it.next(), arrayList);
            }
        } else if (ps1Var instanceof ow1) {
            arrayList.add(((ow1) ps1Var).a);
        } else {
            arrayList.add(new pr1(ps1Var));
        }
    }

    public static String g(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        int i5 = mze.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    public static final qhe g0(e0f e0fVar, p6e p6eVar) {
        c0f c0fVar = e0fVar.b;
        phe pheVar = null;
        ohe oheVar = c0fVar != null ? new ohe(c0fVar.a, c0fVar.b) : null;
        ArrayList arrayList = new ArrayList(q23.H(hw4.a, 10));
        if (e0fVar.a != null && p6eVar != null) {
            pheVar = new phe(p6eVar);
        }
        return new qhe(pheVar, oheVar, arrayList);
    }

    public static final rn1 h(i26 i26Var) {
        return new rn1(i26Var, bw4.a, -2, 1);
    }

    public static final b12 h0(pj5 pj5Var, k26 k26Var) {
        int i = am5.a;
        return new b12(k26Var, pj5Var, bw4.a, -2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable i(defpackage.pj5 r5, defpackage.rj5 r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.jl5
            if (r0 == 0) goto L13
            r0 = r7
            jl5 r0 = (defpackage.jl5) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            jl5 r0 = new jl5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            l7c r5 = r0.o
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L29
            goto L4e
        L29:
            r6 = move-exception
            r1 = r6
            goto L53
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            defpackage.wx3.H(r7)
            l7c r7 = new l7c
            r7.<init>()
            ac r2 = new ac     // Catch: java.lang.Throwable -> L50
            r4 = 19
            r2.<init>(r6, r4, r7)     // Catch: java.lang.Throwable -> L50
            r0.o = r7     // Catch: java.lang.Throwable -> L50
            r0.Y = r3     // Catch: java.lang.Throwable -> L50
            java.lang.Object r5 = r5.c(r2, r0)     // Catch: java.lang.Throwable -> L50
            if (r5 != r1) goto L4e
            goto L82
        L4e:
            r1 = 0
            goto L82
        L50:
            r5 = move-exception
            r1 = r5
            r5 = r7
        L53:
            java.lang.Object r5 = r5.a
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L5f
            boolean r6 = r5.equals(r1)
            if (r6 != 0) goto L7f
        L5f:
            xhd r6 = defpackage.xhd.c
            hu3 r7 = r0.b
            fu3 r6 = r7.get(r6)
            g37 r6 = (defpackage.g37) r6
            if (r6 == 0) goto L80
            boolean r7 = r6.isCancelled()
            if (r7 != 0) goto L72
            goto L80
        L72:
            java.util.concurrent.CancellationException r6 = r6.getCancellationException()
            if (r6 == 0) goto L80
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L7f
            goto L80
        L7f:
            throw r1
        L80:
            if (r5 != 0) goto L83
        L82:
            return r1
        L83:
            boolean r6 = r1 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L8b
            defpackage.jjd.d(r5, r1)
            throw r5
        L8b:
            defpackage.jjd.d(r1, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.i(pj5, rj5, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static final void i0(t4b t4bVar, WorkDatabase workDatabase, sa3 sa3Var, List list, ztf ztfVar, Set set) {
        buf bufVarY = workDatabase.y();
        String str = ztfVar.a;
        ztf ztfVarL = bufVarY.l(str);
        if (ztfVarL == null) {
            throw new IllegalArgumentException(wn6.i("Worker with ", str, " doesn't exist"));
        }
        if (ztfVarL.b.a()) {
            return;
        }
        if (ztfVarL.d() ^ ztfVar.d()) {
            StringBuilder sb = new StringBuilder("Can't update ");
            sb.append(ztfVarL.d() ? "Periodic" : "OneTime");
            sb.append(" Worker to ");
            throw new UnsupportedOperationException(wn6.l(sb, ztfVar.d() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
        }
        boolean zD = t4bVar.d(str);
        if (!zD) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((rmc) it.next()).d(str);
            }
        }
        workDatabase.q(new xe8(workDatabase, ztfVar, ztfVarL, list, str, set, zD));
        if (zD) {
            return;
        }
        dnc.a(sa3Var, workDatabase, list);
    }

    public static void j(Boolean bool) {
        if (!bool.booleanValue()) {
            throw new IllegalArgumentException();
        }
    }

    public static void j0(String str) {
        synchronized (c) {
            c(str, null);
        }
    }

    public static void k(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void k0(String str, Throwable th) {
        synchronized (c) {
            c(str, th);
        }
    }

    public static void l(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(K(str, objArr));
        }
    }

    public static final Object l0(long j, i26 i26Var, Continuation continuation) {
        if (j > 0) {
            return a0(new yje(j, continuation), i26Var);
        }
        throw new TimeoutCancellationException("Timed out immediately", null);
    }

    public static void m(int i, int i2) {
        String strK;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strK = K("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(wn6.h(i2, "negative size: "));
                }
                strK = K("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m0(long r7, defpackage.i26 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.zje
            if (r0 == 0) goto L13
            r0 = r10
            zje r0 = (defpackage.zje) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            zje r0 = new zje
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            l7c r7 = r0.o
            defpackage.wx3.H(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L2a
            goto L58
        L2a:
            r8 = move-exception
            goto L5b
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            defpackage.wx3.H(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L3e
            return r3
        L3e:
            l7c r10 = new l7c
            r10.<init>()
            r0.getClass()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r0.o = r10     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r0.Y = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            yje r2 = new yje     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r2.<init>(r7, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            r10.a = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            java.lang.Object r10 = a0(r2, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L59
            if (r10 != r1) goto L58
            return r1
        L58:
            return r10
        L59:
            r8 = move-exception
            r7 = r10
        L5b:
            g37 r9 = r8.a
            java.lang.Object r7 = r7.a
            if (r9 != r7) goto L62
            return r3
        L62:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.m0(long, i26, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void n(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void o(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static final Object p(pj5 pj5Var, Continuation continuation) {
        Object objC = pj5Var.c(bl9.a, continuation);
        return objC == pu3.a ? objC : jue.a;
    }

    public static final Object q(pj5 pj5Var, i26 i26Var, Continuation continuation) {
        Object objP = p(f(P(pj5Var, i26Var), 0, 2), continuation);
        return objP == pu3.a ? objP : jue.a;
    }

    public static final bc r(pj5 pj5Var, pj5 pj5Var2, pj5 pj5Var3, pj5 pj5Var4, o26 o26Var) {
        return new bc(new pj5[]{pj5Var, pj5Var2, pj5Var3, pj5Var4}, 20, o26Var);
    }

    public static final bc s(pj5 pj5Var, pj5 pj5Var2, pj5 pj5Var3, m26 m26Var) {
        return new bc(new pj5[]{pj5Var, pj5Var2, pj5Var3}, 19, m26Var);
    }

    public static udd t(int i) {
        if (i != 0 && i == 1) {
            return new sx3();
        }
        return new kgc();
    }

    public static void u(Exception exc, String str) {
        synchronized (c) {
            c(str, exc);
        }
    }

    public static void v(String str) {
        synchronized (c) {
            c(str, null);
        }
    }

    public static final zdc w(Context context, String str, Class cls) {
        if (true ^ (str == null || h0e.c0(str))) {
            return new zdc(context, str, cls);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
    }

    public static final pj5 x(pj5 pj5Var, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
        }
        if (j == 0) {
            return pj5Var;
        }
        return new tj5(0, new al5(new je2(j, 1), pj5Var, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.gj4 y(defpackage.pj5 r3, defpackage.i26 r4) {
        /*
            r0 = 2
            defpackage.ete.g(r0, r4)
            t13 r0 = defpackage.lp.c
            boolean r1 = r3 instanceof defpackage.gj4
            if (r1 == 0) goto L16
            r1 = r3
            gj4 r1 = (defpackage.gj4) r1
            u16 r2 = r1.b
            if (r2 != r0) goto L16
            i26 r0 = r1.c
            if (r0 != r4) goto L16
            goto L1c
        L16:
            gj4 r0 = new gj4
            r0.<init>(r3, r4)
            r3 = r0
        L1c:
            gj4 r3 = (defpackage.gj4) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.y(pj5, i26):gj4");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.pj5 z(defpackage.pj5 r4) {
        /*
            boolean r0 = r4 instanceof defpackage.zqd
            if (r0 == 0) goto L5
            goto L21
        L5:
            vg0 r0 = defpackage.lp.d
            t13 r1 = defpackage.lp.c
            boolean r2 = r4 instanceof defpackage.gj4
            if (r2 == 0) goto L19
            r2 = r4
            gj4 r2 = (defpackage.gj4) r2
            u16 r3 = r2.b
            if (r3 != r1) goto L19
            i26 r1 = r2.c
            if (r1 != r0) goto L19
            goto L1f
        L19:
            gj4 r1 = new gj4
            r1.<init>(r4, r0)
            r4 = r1
        L1f:
            gj4 r4 = (defpackage.gj4) r4
        L21:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.z(pj5):pj5");
    }
}
