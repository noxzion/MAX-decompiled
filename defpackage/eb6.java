package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class eb6 implements wkd {
    public final Context a;
    public final hcd b;
    public final s0c c;
    public final ContextScope d;
    public final String e;
    public l0g f;
    public int g;
    public n6g h;

    public eb6(Context context, pae paeVar) {
        this.a = context;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.b = hcdVarB;
        this.c = new s0c(hcdVarB);
        this.d = n1g.a(((n3a) paeVar).c().getImmediate());
        String name = eb6.class.getName();
        this.e = name;
        r7e r7eVar = new r7e(new gz3(18, this));
        this.g = 6;
        if (d8.z(context, (db6) r7eVar.getValue(), new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), "com.google.android.gms.auth.api.phone.permission.SEND", 2) == null) {
            udd.u(name, new uu3("SMS Retriever registration failed"), null, new Object[0]);
        }
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.eb6 r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9.getClass()
            java.lang.String r0 = "[0-9]{"
            boolean r1 = r11 instanceof defpackage.bb6
            if (r1 == 0) goto L18
            r1 = r11
            bb6 r1 = (defpackage.bb6) r1
            int r2 = r1.x0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.x0 = r2
            goto L1d
        L18:
            bb6 r1 = new bb6
            r1.<init>(r9, r11)
        L1d:
            java.lang.Object r11 = r1.Z
            pu3 r2 = defpackage.pu3.a
            int r3 = r1.x0
            java.lang.String r4 = ", message="
            java.lang.String r5 = "sms code matching failed: codeLength="
            r6 = 0
            r7 = 0
            r8 = 1
            if (r3 == 0) goto L43
            if (r3 != r8) goto L3b
            java.io.Serializable r9 = r1.Y
            java.lang.String r10 = r1.X
            eb6 r0 = r1.o
            defpackage.wx3.H(r11)
            r11 = r9
            r9 = r0
            goto Lb2
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            defpackage.wx3.H(r11)
            int r11 = r9.g     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L6c
            r3.append(r11)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r11 = "}"
            r3.append(r11)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r11 = r3.toString()     // Catch: java.lang.Throwable -> L6c
            java.util.regex.Pattern r11 = java.util.regex.Pattern.compile(r11)     // Catch: java.lang.Throwable -> L6c
            java.util.regex.Matcher r11 = r11.matcher(r10)     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r11.find()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L6e
            java.lang.String r11 = r11.group(r7)     // Catch: java.lang.Throwable -> L6c
            goto L76
        L6c:
            r11 = move-exception
            goto L70
        L6e:
            r11 = r6
            goto L76
        L70:
            kcc r0 = new kcc
            r0.<init>(r11)
            r11 = r0
        L76:
            boolean r0 = r11 instanceof defpackage.kcc
            r0 = r0 ^ r8
            if (r0 == 0) goto Lb2
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto La1
            uu3 r0 = new uu3
            int r1 = r9.g
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r2.append(r1)
            r2.append(r4)
            r2.append(r10)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r2 = r9.e
            defpackage.udd.u(r2, r0, r6, r1)
            goto Lb2
        La1:
            hcd r3 = r9.b
            r1.o = r9
            r1.X = r10
            r1.Y = r11
            r1.x0 = r8
            java.lang.Object r0 = r3.a(r0, r1)
            if (r0 != r2) goto Lb2
            goto Lda
        Lb2:
            java.lang.Throwable r11 = defpackage.mcc.a(r11)
            if (r11 == 0) goto Ld8
            java.lang.String r0 = r9.e
            uu3 r1 = new uu3
            int r9 = r9.g
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r2.append(r9)
            r2.append(r4)
            r2.append(r10)
            java.lang.String r9 = r2.toString()
            r1.<init>(r9, r11)
            java.lang.Object[] r9 = new java.lang.Object[r7]
            defpackage.udd.u(r0, r1, r6, r9)
        Ld8:
            jue r2 = defpackage.jue.a
        Lda:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb6.a(eb6, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        n6g n6gVarC;
        if (this.h != null) {
            udd.q(this.e, "task not null! skip start retriever");
            return;
        }
        n6g n6gVar = null;
        if (this.f == null) {
            this.f = new l0g(this.a, l0g.B0, null, new hk9(6));
        }
        l0g l0gVar = this.f;
        if (l0gVar != null && (n6gVarC = l0gVar.c(1, new szf())) != null) {
            xp xpVar = new xp(2, new gw2(17, this));
            c27 c27Var = cee.a;
            n6gVarC.d(c27Var, xpVar);
            n6gVarC.i(new ab6(this));
            n6gVarC.c(c27Var, new ab6(this));
            n6gVarC.a(c27Var, new ab6(this));
            n6gVar = n6gVarC;
        }
        this.h = n6gVar;
    }
}
