package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import one.me.sdk.vendor.StoreServicesInfo$ServicesException;
import one.me.sdk.vendor.StoreServicesInfo$ServicesNotAvailableException;
import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;

/* loaded from: classes2.dex */
public final class b9e implements pp7 {
    public final t97 X;
    public final t97 Y;
    public final ContextScope Z;
    public final String a = b9e.class.getName();
    public final t97 b;
    public final t97 c;
    public final t97 o;

    public b9e(t97 t97Var, t97 t97Var2, t97 t97Var3, b27 b27Var, t97 t97Var4, t97 t97Var5, ku3 ku3Var) {
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
        this.Y = t97Var5;
        this.Z = n1g.a(b27Var.a.limitedParallelism(1, "vendor").plus(ku3Var));
    }

    @Override // defpackage.pp7
    public final void a() {
        n1g.c(this.Z, null);
    }

    public final f03 b() {
        return (f03) this.c.getValue();
    }

    public final pv3 c() {
        return (pv3) this.Y.getValue();
    }

    public final String d() {
        String string = ((lqc) b()).g.getString("user.fcmToken", null);
        if (string != null && string.length() != 0) {
            g().getClass();
            if ("GCM".equals(((lqc) b()).g.getString("user.pushDeviceType", null))) {
                return string;
            }
        }
        xs7.E(this.Z, null, null, new y8e(this, (SystemServicesManager$PushTokenGeneratedListener) this.X.getValue(), null), 3);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            java.lang.String r0 = "getPushToken: got "
            boolean r1 = r7 instanceof defpackage.z8e
            if (r1 == 0) goto L15
            r1 = r7
            z8e r1 = (defpackage.z8e) r1
            int r2 = r1.w0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.w0 = r2
            goto L1a
        L15:
            z8e r1 = new z8e
            r1.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r1.Y
            pu3 r2 = defpackage.pu3.a
            int r3 = r1.w0
            r4 = 1
            if (r3 == 0) goto L38
            if (r3 != r4) goto L30
            one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener r6 = r1.X
            b9e r5 = r1.o
            defpackage.wx3.H(r7)     // Catch: java.lang.Exception -> L2d
            goto L4e
        L2d:
            r6 = move-exception
            goto La0
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            defpackage.wx3.H(r7)
            ezd r7 = r5.g()     // Catch: java.lang.Exception -> L2d
            r1.o = r5     // Catch: java.lang.Exception -> L2d
            r1.X = r6     // Catch: java.lang.Exception -> L2d
            r1.w0 = r4     // Catch: java.lang.Exception -> L2d
            fb6 r7 = (defpackage.fb6) r7     // Catch: java.lang.Exception -> L2d
            java.lang.Object r7 = r7.b(r1)     // Catch: java.lang.Exception -> L2d
            if (r7 != r2) goto L4e
            return r2
        L4e:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L2d
            java.lang.String r1 = r5.a     // Catch: java.lang.Exception -> L2d
            if (r7 == 0) goto L5e
            int r2 = r7.length()     // Catch: java.lang.Exception -> L2d
            if (r2 != 0) goto L5b
            goto L5e
        L5b:
            java.lang.String r2 = "normal"
            goto L60
        L5e:
            java.lang.String r2 = "empty"
        L60:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2d
            r3.<init>(r0)     // Catch: java.lang.Exception -> L2d
            r3.append(r2)     // Catch: java.lang.Exception -> L2d
            java.lang.String r0 = " token"
            r3.append(r0)     // Catch: java.lang.Exception -> L2d
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L2d
            defpackage.udd.q(r1, r0)     // Catch: java.lang.Exception -> L2d
            f03 r0 = r5.b()     // Catch: java.lang.Exception -> L2d
            lqc r0 = (defpackage.lqc) r0     // Catch: java.lang.Exception -> L2d
            java.lang.String r1 = "user.fcmToken"
            r0.l(r1, r7)     // Catch: java.lang.Exception -> L2d
            f03 r0 = r5.b()     // Catch: java.lang.Exception -> L2d
            ezd r1 = r5.g()     // Catch: java.lang.Exception -> L2d
            r1.getClass()     // Catch: java.lang.Exception -> L2d
            java.lang.String r1 = "GCM"
            lqc r0 = (defpackage.lqc) r0     // Catch: java.lang.Exception -> L2d
            java.lang.String r2 = "user.pushDeviceType"
            r0.l(r2, r1)     // Catch: java.lang.Exception -> L2d
            if (r7 == 0) goto La7
            int r0 = r7.length()     // Catch: java.lang.Exception -> L2d
            if (r0 != 0) goto L9c
            goto La7
        L9c:
            r6.onPushTokenGenerated(r7)     // Catch: java.lang.Exception -> L2d
            goto La7
        La0:
            java.lang.String r5 = r5.a
            java.lang.String r7 = "getPushToken: failed"
            defpackage.udd.s(r5, r7, r6)
        La7:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9e.e(one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String f() {
        ih5 ih5Var;
        fb6 fb6Var = (fb6) g();
        if (!fb6Var.a()) {
            throw new StoreServicesInfo$ServicesNotAvailableException();
        }
        r7e r7eVar = fb6Var.c;
        n6g n6gVarC = null;
        if (r7eVar.a() && (ih5Var = (ih5) r7eVar.getValue()) != null) {
            try {
                Object obj = lh5.m;
                ih5Var.a();
                n6gVarC = ((lh5) ih5Var.d.a(mh5.class)).c();
            } catch (Exception e) {
                udd.s(fb6Var.b, "getInstanceIdTask: failed to get FirebaseInstanceId", e);
            }
        }
        if (n6gVarC == null) {
            throw new StoreServicesInfo$ServicesException("failed to get instance id task");
        }
        try {
            return (String) gwf.a(n6gVarC);
        } catch (Exception e2) {
            throw new StoreServicesInfo$ServicesException("getServiceInstanceId: getInstanceId failed", e2);
        }
    }

    public final ezd g() {
        return (ezd) this.b.getValue();
    }
}
