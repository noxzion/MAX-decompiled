package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zd2 implements yt, o8c {
    public final long a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public zd2(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, gd2 gd2Var, long j, Set set, t78 t78Var) {
        this.b = gd2Var;
        this.a = j;
        this.c = set;
        this.d = t78Var;
        this.e = zd2.class.getName();
        this.f = t97Var;
        this.g = t97Var2;
        this.h = t97Var3;
        this.i = t97Var4;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.o8c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(long r28, int r30, int r31, long r32, long r34, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.a(long, int, int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(int r17, long r18, long r20, kotlin.coroutines.Continuation r22) {
        /*
            r16 = this;
            r10 = r16
            r0 = r22
            boolean r1 = r0 instanceof defpackage.yd2
            if (r1 == 0) goto L18
            r1 = r0
            yd2 r1 = (defpackage.yd2) r1
            int r2 = r1.y0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.y0 = r2
        L16:
            r11 = r1
            goto L1e
        L18:
            yd2 r1 = new yd2
            r1.<init>(r10, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r11.w0
            pu3 r12 = defpackage.pu3.a
            int r1 = r11.y0
            r13 = 2
            r2 = 1
            if (r1 == 0) goto L46
            if (r1 == r2) goto L38
            if (r1 != r13) goto L30
            defpackage.wx3.H(r0)
            goto L88
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            long r1 = r11.Y
            int r3 = r11.Z
            long r4 = r11.X
            zd2 r6 = r11.o
            defpackage.wx3.H(r0)
            r14 = r4
            r10 = r6
            goto L6e
        L46:
            defpackage.wx3.H(r0)
            r11.o = r10
            r14 = r18
            r11.X = r14
            r9 = r17
            r11.Z = r9
            r7 = r20
            r11.Y = r7
            r11.y0 = r2
            r3 = 0
            r5 = 0
            r0 = r16
            r1 = r18
            r4 = r17
            r9 = r11
            java.lang.Object r0 = r0.a(r1, r3, r4, r5, r7, r9)
            if (r0 != r12) goto L6a
            return r12
        L6a:
            r3 = r17
            r1 = r20
        L6e:
            java.lang.Object r0 = r10.b
            yt r0 = (defpackage.yt) r0
            r4 = 0
            r11.o = r4
            r11.y0 = r13
            r16 = r0
            r17 = r3
            r18 = r14
            r20 = r1
            r22 = r11
            java.lang.Object r0 = r16.b(r17, r18, r20, r22)
            if (r0 != r12) goto L88
            return r12
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.b(int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(int r19, long r20, long r22, kotlin.coroutines.Continuation r24) {
        /*
            r18 = this;
            r10 = r18
            r0 = r24
            boolean r1 = r0 instanceof defpackage.xd2
            if (r1 == 0) goto L18
            r1 = r0
            xd2 r1 = (defpackage.xd2) r1
            int r2 = r1.y0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.y0 = r2
        L16:
            r11 = r1
            goto L1e
        L18:
            xd2 r1 = new xd2
            r1.<init>(r10, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r11.w0
            pu3 r12 = defpackage.pu3.a
            int r1 = r11.y0
            r13 = 2
            r2 = 1
            if (r1 == 0) goto L46
            if (r1 == r2) goto L38
            if (r1 != r13) goto L30
            defpackage.wx3.H(r0)
            goto L8f
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            long r1 = r11.Y
            int r3 = r11.Z
            long r4 = r11.X
            zd2 r6 = r11.o
            defpackage.wx3.H(r0)
            r14 = r4
            r10 = r6
            goto L75
        L46:
            defpackage.wx3.H(r0)
            r11.o = r10
            r14 = r20
            r11.X = r14
            r9 = r19
            r11.Z = r9
            r7 = r22
            r11.Y = r7
            r11.y0 = r2
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 0
            r0 = r18
            r1 = r20
            r3 = r19
            r5 = r22
            r7 = r16
            r9 = r11
            java.lang.Object r0 = r0.a(r1, r3, r4, r5, r7, r9)
            if (r0 != r12) goto L71
            return r12
        L71:
            r3 = r19
            r1 = r22
        L75:
            java.lang.Object r0 = r10.b
            yt r0 = (defpackage.yt) r0
            r4 = 0
            r11.o = r4
            r11.y0 = r13
            r18 = r0
            r19 = r3
            r20 = r14
            r22 = r1
            r24 = r11
            java.lang.Object r0 = r18.d(r19, r20, r22, r24)
            if (r0 != r12) goto L8f
            return r12
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.d(int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public lr1 e(String str) throws CameraUnavailableException {
        if (!((ArrayList) this.g).contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        or1 or1VarF = f(str);
        v80 v80Var = (v80) this.d;
        Executor executor = v80Var.a;
        return new lr1((Context) this.b, (ku1) this.f, str, or1VarF, (ope) this.c, (bv1) this.e, executor, v80Var.b, (si4) this.h, this.a);
    }

    public or1 f(String str) throws CameraUnavailableException {
        HashMap map = (HashMap) this.i;
        try {
            or1 or1Var = (or1) map.get(str);
            if (or1Var != null) {
                return or1Var;
            }
            or1 or1Var2 = new or1((ku1) this.f, str);
            map.put(str, or1Var2);
            return or1Var2;
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    public zd2(Context context, v80 v80Var, wu1 wu1Var, long j) throws InitializationException, CameraAccessExceptionCompat {
        lu1 lu1Var;
        this.i = new HashMap();
        this.b = context;
        this.d = v80Var;
        String strQ = null;
        if (Build.VERSION.SDK_INT >= 30) {
            lu1Var = new mu1(context, null);
        } else {
            lu1Var = new lu1(context, null);
        }
        ku1 ku1Var = new ku1(lu1Var);
        this.f = ku1Var;
        this.h = si4.b(context);
        try {
            ArrayList arrayList = new ArrayList();
            ibe ibeVar = ku1Var.a;
            ibeVar.getClass();
            try {
                List<String> listAsList = Arrays.asList(((CameraManager) ibeVar.b).getCameraIdList());
                if (wu1Var == null) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        strQ = gt0.q(ku1Var, wu1Var.b(), listAsList);
                    } catch (IllegalStateException unused) {
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listAsList) {
                        if (!str.equals(strQ)) {
                            arrayList2.add(f(str));
                        }
                    }
                    Iterator it2 = wu1Var.a(arrayList2).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((fu1) it2.next()).d());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    if (!str2.equals("0") && !str2.equals("1")) {
                        if (js.x((ku1) this.f, str2)) {
                            arrayList3.add(str2);
                        }
                    } else {
                        arrayList3.add(str2);
                    }
                }
                this.g = arrayList3;
                ope opeVar = new ope((ku1) this.f);
                this.c = opeVar;
                bv1 bv1Var = new bv1(opeVar);
                this.e = bv1Var;
                ((ArrayList) opeVar.o).add(bv1Var);
                this.a = j;
            } catch (CameraAccessException e) {
                throw new CameraAccessExceptionCompat(e);
            }
        } catch (CameraAccessExceptionCompat e2) {
            throw new InitializationException(new CameraUnavailableException(e2));
        } catch (CameraUnavailableException e3) {
            throw new InitializationException(e3);
        }
    }
}
