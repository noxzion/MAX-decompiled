package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class dfd extends a implements ok {
    public static final /* synthetic */ int S0 = 0;
    public final boolean O0;
    public final h2d P0;
    public final Bundle Q0;
    public final Integer R0;

    public dfd(Context context, Looper looper, h2d h2dVar, Bundle bundle, oa6 oa6Var, pa6 pa6Var) {
        super(context, looper, 44, h2dVar, oa6Var, pa6Var);
        this.O0 = true;
        this.P0 = h2dVar;
        this.Q0 = bundle;
        this.R0 = (Integer) h2dVar.Z;
    }

    @Override // defpackage.ok
    public final int g() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, defpackage.ok
    public final boolean j() {
        return this.O0;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof b0g ? (b0g) iInterfaceQueryLocalInterface : new b0g(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle n() {
        h2d h2dVar = this.P0;
        boolean zEquals = this.c.getPackageName().equals((String) h2dVar.o);
        Bundle bundle = this.Q0;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) h2dVar.o);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String p() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.signin.service.START";
    }

    public final void w() {
        e(new za6(this));
    }

    public final void x(yzf yzfVar) {
        boolean z = false;
        a24.p(yzfVar, "Expecting a valid ISignInCallbacks");
        try {
            Account account = (Account) this.P0.a;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? vyd.a(this.c).b() : null;
            Integer num = this.R0;
            a24.o(num);
            p0g p0gVar = new p0g(2, account, num.intValue(), googleSignInAccountB);
            b0g b0gVar = (b0g) o();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(b0gVar.e);
            int i = kzf.a;
            parcelObtain.writeInt(1);
            int iN0 = ek8.n0(parcelObtain, 20293);
            ek8.p0(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            ek8.j0(parcelObtain, 2, p0gVar, 0);
            ek8.o0(parcelObtain, iN0);
            parcelObtain.writeStrongBinder(yzfVar.asBinder());
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                b0gVar.d.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            try {
                rzf rzfVar = (rzf) yzfVar;
                rzfVar.e.post(new q36(rzfVar, new k0g(1, new nd3(8, null), null), z, 28));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
