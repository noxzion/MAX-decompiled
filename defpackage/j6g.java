package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class j6g extends bzf {
    public final Context d;

    public j6g(Context context) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 6);
        this.d = context;
    }

    @Override // defpackage.bzf
    public final boolean J0(int i, Parcel parcel, Parcel parcel2) throws PackageManager.NameNotFoundException {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        Context context = this.d;
        if (i == 1) {
            K0();
            vyd vydVarA = vyd.a(context);
            GoogleSignInAccount googleSignInAccountB = vydVarA.b();
            GoogleSignInOptions googleSignInOptionsC = GoogleSignInOptions.z0;
            if (googleSignInAccountB != null) {
                googleSignInOptionsC = vydVarA.c();
            }
            a24.o(googleSignInOptionsC);
            l0g l0gVar = new l0g(context, v60.a, googleSignInOptionsC, new hk9(6));
            fzf fzfVar = l0gVar.w0;
            Context context2 = l0gVar.a;
            if (googleSignInAccountB != null) {
                boolean z = l0gVar.e() == 3;
                Object[] objArr = new Object[0];
                jn jnVar = h4g.a;
                if (jnVar.b <= 3) {
                    jnVar.r("Revoking access", objArr);
                }
                String strE = vyd.a(context2).e("refreshToken");
                h4g.a(context2);
                if (!z) {
                    n4g n4gVar = new n4g(fzfVar, 1);
                    fzfVar.a(n4gVar);
                    basePendingResult2 = n4gVar;
                } else if (strE == null) {
                    jn jnVar2 = x2g.c;
                    Status status = new Status(4, null, null, null);
                    a24.h("Status code must not be SUCCESS", !false);
                    BasePendingResult g0gVar = new g0g(status);
                    g0gVar.b0(status);
                    basePendingResult2 = g0gVar;
                } else {
                    x2g x2gVar = new x2g(strE);
                    new Thread(x2gVar).start();
                    basePendingResult2 = x2gVar.b;
                }
                basePendingResult2.X(new o0g(basePendingResult2, new vde(), new lk9()));
            } else {
                boolean z2 = l0gVar.e() == 3;
                Object[] objArr2 = new Object[0];
                jn jnVar3 = h4g.a;
                if (jnVar3.b <= 3) {
                    jnVar3.r("Signing out", objArr2);
                }
                h4g.a(context2);
                if (z2) {
                    occ occVar = Status.X;
                    BasePendingResult lsdVar = new lsd(fzfVar);
                    lsdVar.b0(occVar);
                    basePendingResult = lsdVar;
                } else {
                    n4g n4gVar2 = new n4g(fzfVar, 0);
                    fzfVar.a(n4gVar2);
                    basePendingResult = n4gVar2;
                }
                basePendingResult.X(new o0g(basePendingResult, new vde(), new lk9()));
            }
        } else {
            if (i != 2) {
                return false;
            }
            K0();
            u5g.l(context).h();
        }
        return true;
    }

    public final void K0() throws PackageManager.NameNotFoundException {
        AppOpsManager appOpsManager;
        int callingUid = Binder.getCallingUid();
        Context context = this.d;
        u5g u5gVarA = suf.a(context);
        u5gVarA.getClass();
        try {
            appOpsManager = (AppOpsManager) ((Context) u5gVarA.b).getSystemService("appops");
        } catch (PackageManager.NameNotFoundException | SecurityException unused) {
        }
        if (appOpsManager == null) {
            throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
        }
        appOpsManager.checkPackage(callingUid, "com.google.android.gms");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
        za6 za6VarQ = za6.Q(context);
        za6VarQ.getClass();
        if (packageInfo != null) {
            if (za6.X(packageInfo, false)) {
                return;
            }
            if (za6.X(packageInfo, true)) {
                Context context2 = (Context) za6VarQ.a;
                if (!xa6.c) {
                    try {
                        PackageInfo packageInfo2 = ((Context) suf.a(context2).b).getPackageManager().getPackageInfo("com.google.android.gms", 64);
                        za6.Q(context2);
                        if (packageInfo2 == null || za6.X(packageInfo2, false) || !za6.X(packageInfo2, true)) {
                            xa6.b = false;
                        } else {
                            xa6.b = true;
                        }
                        xa6.c = true;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        xa6.c = true;
                    } catch (Throwable th) {
                        xa6.c = true;
                        throw th;
                    }
                }
                if (xa6.b || !"user".equals(Build.TYPE)) {
                    return;
                }
            }
        }
        int callingUid2 = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(52);
        sb.append("Calling UID ");
        sb.append(callingUid2);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }
}
