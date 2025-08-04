package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.graphics.drawable.IconCompat;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class x19 implements l19, pp7 {
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public Integer x0;
    public final ContextScope y0;
    public final grd z0;

    public x19(Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, aqc aqcVar, pae paeVar, ku3 ku3Var) {
        this.a = context;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
        this.Y = t97Var5;
        this.Z = t97Var7;
        this.w0 = t97Var8;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b().limitedParallelism(1, "notif-bundled").plus(ku3Var));
        this.y0 = contextScopeA;
        String string = context.getString(avb.tt_you);
        wna wnaVar = new wna();
        wnaVar.a = string;
        wnaVar.b = null;
        wnaVar.c = null;
        wnaVar.d = null;
        wnaVar.e = false;
        wnaVar.f = false;
        this.z0 = hrd.a(wnaVar);
        lqc lqcVar = (lqc) ((f03) aqcVar.a.getValue());
        pj5 pj5VarZ = ez3.z(new ck5(lqcVar.h, new zm5(new kqc(lqcVar, 0), null)));
        xs7.E(contextScopeA, null, ru3.a, new mk5(new ck5(new v11(new u09((cw1) (pj5VarZ instanceof cw1 ? pj5VarZ : new ew1(pj5VarZ)), 1), this, aqcVar, 6), new p19(t97Var6, t97Var3, this, null), 5), null), 1);
    }

    public static wna b(hr8 hr8Var) {
        long j = hr8Var.g;
        if (j == 0) {
            j = hr8Var.c;
        }
        String strValueOf = String.valueOf(j);
        Bitmap bitmap = hr8Var.h;
        IconCompat iconCompatB = bitmap != null ? IconCompat.b(bitmap) : null;
        wna wnaVar = new wna();
        wnaVar.a = hr8Var.f;
        wnaVar.b = iconCompatB;
        wnaVar.c = null;
        wnaVar.d = strValueOf;
        wnaVar.e = false;
        wnaVar.f = false;
        return wnaVar;
    }

    @Override // defpackage.pp7
    public final void a() {
    }

    public final Object c(Continuation continuation) {
        udd.q("x19", "cancelAll");
        h().a(g().e());
        Object objB = ((fj2) this.c.getValue()).b(continuation);
        return objB == pu3.a ? objB : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(long r10, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            r0 = 1
            boolean r1 = r12 instanceof defpackage.q19
            if (r1 == 0) goto L14
            r1 = r12
            q19 r1 = (defpackage.q19) r1
            int r2 = r1.w0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.w0 = r2
            goto L19
        L14:
            q19 r1 = new q19
            r1.<init>(r9, r12)
        L19:
            java.lang.Object r12 = r1.Y
            pu3 r2 = defpackage.pu3.a
            int r3 = r1.w0
            jue r4 = defpackage.jue.a
            r5 = 0
            if (r3 == 0) goto L38
            if (r3 != r0) goto L30
            int r9 = r1.X
            x19 r10 = r1.o
            defpackage.wx3.H(r12)
            r12 = r9
            r9 = r10
            goto L84
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            defpackage.wx3.H(r12)
            r6 = 0
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            java.lang.String r3 = "x19"
            if (r12 != 0) goto L49
            java.lang.String r9 = "cancelServerChatId: failed, serverChatId == 0L"
            defpackage.udd.s(r3, r9, r5)
            return r4
        L49:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r6 = "cancelServerChatId: serverChatId="
            r12.<init>(r6)
            r12.append(r10)
            java.lang.String r12 = r12.toString()
            defpackage.udd.q(r3, r12)
            h7a r12 = r9.g()
            r12.getClass()
            int r12 = (int) r10
            r3 = 32
            long r6 = r10 >> r3
            int r3 = (int) r6
            int r12 = r12 + r3
            o7a r3 = r9.h()
            r3.a(r12)
            t97 r3 = r9.c
            java.lang.Object r3 = r3.getValue()
            fj2 r3 = (defpackage.fj2) r3
            r1.o = r9
            r1.X = r12
            r1.w0 = r0
            java.lang.Object r10 = r3.a(r10, r1)
            if (r10 != r2) goto L84
            return r2
        L84:
            o7a r10 = r9.h()
            r10.getClass()
            android.app.NotificationManager r10 = r10.i()     // Catch: java.lang.Throwable -> Lcd
            android.service.notification.StatusBarNotification[] r10 = r10.getActiveNotifications()     // Catch: java.lang.Throwable -> Lcd
            int r11 = r10.length
            if (r11 != 0) goto L97
            goto Lcd
        L97:
            int r11 = r10.length
            r1 = 0
            r2 = r1
            r3 = r2
        L9b:
            java.lang.String r6 = "MESS_GROUP_NOTIF"
            if (r1 >= r11) goto Lb8
            r7 = r10[r1]
            java.lang.String r8 = r7.getTag()
            boolean r6 = r6.equalsIgnoreCase(r8)
            if (r6 == 0) goto Lad
            r5 = r7
            goto Lb6
        Lad:
            int r6 = r7.getId()
            if (r6 != r12) goto Lb5
            int r2 = r2 + r0
            goto Lb6
        Lb5:
            int r3 = r3 + r0
        Lb6:
            int r1 = r1 + r0
            goto L9b
        Lb8:
            if (r5 == 0) goto Lbe
            if (r2 < 0) goto Lcd
            if (r3 != 0) goto Lcd
        Lbe:
            o7a r10 = r9.h()
            h7a r9 = r9.g()
            int r9 = r9.e()
            r10.b(r9, r6)
        Lcd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x19.d(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String e(boolean z) {
        String str;
        boolean zC = ((kdf) ((aq) this.b.getValue())).c();
        t97 t97Var = this.Y;
        if (zC) {
            en9 en9Var = (en9) t97Var.getValue();
            en9Var.c.getClass();
            if (en9Var.g("ru.oneme.app.inapp.2") == null) {
                en9Var.e(en9Var.d());
            }
            return "ru.oneme.app.inapp.2";
        }
        if (z) {
            en9 en9Var2 = (en9) t97Var.getValue();
            en9Var2.c.getClass();
            str = "ru.oneme.app.dialogs";
            if (en9Var2.g("ru.oneme.app.dialogs") == null) {
                en9Var2.e(en9Var2.c());
            }
        } else {
            en9 en9Var3 = (en9) t97Var.getValue();
            en9Var3.c.getClass();
            str = "ru.oneme.app.chats";
            if (en9Var3.g("ru.oneme.app.chats") == null) {
                en9Var3.e(en9Var3.b());
            }
        }
        return str;
    }

    public final un9 f(String str) {
        Context context = this.a;
        un9 un9Var = str == null ? new un9(context, null) : new un9(context, str);
        g().getClass();
        un9Var.F.icon = dob.ic_notification;
        g().d();
        un9Var.x = -16745729;
        un9Var.v = "msg";
        un9Var.i(16, true);
        return un9Var;
    }

    public final h7a g() {
        return (h7a) this.o.getValue();
    }

    public final o7a h() {
        return (o7a) this.X.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0113 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x19.i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ca -> B:34:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0105 -> B:43:0x0107). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0128 -> B:48:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x012d -> B:50:0x0132). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0146 -> B:55:0x0149). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(defpackage.zb9 r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x19.j(zb9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(defpackage.vo9 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x19.k(vo9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0743 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(defpackage.vo9 r55, kotlin.coroutines.Continuation r56) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1981
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x19.l(vo9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
