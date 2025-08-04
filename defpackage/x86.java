package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes.dex */
public final class x86 extends o3 {
    public static final Parcelable.Creator<x86> CREATOR = new o1g(14);
    public static final Scope[] D0 = new Scope[0];
    public static final ib5[] E0 = new ib5[0];
    public final int A0;
    public boolean B0;
    public final String C0;
    public IBinder X;
    public Scope[] Y;
    public Bundle Z;
    public final int a;
    public final int b;
    public final int c;
    public String o;
    public Account w0;
    public ib5[] x0;
    public ib5[] y0;
    public final boolean z0;

    public x86(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, ib5[] ib5VarArr, ib5[] ib5VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? D0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        ib5[] ib5VarArr3 = E0;
        ib5[] ib5VarArr4 = ib5VarArr == null ? ib5VarArr3 : ib5VarArr;
        ib5VarArr3 = ib5VarArr2 != null ? ib5VarArr2 : ib5VarArr3;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.o = "com.google.android.gms";
        } else {
            this.o = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = x4.d;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface k6gVar = iInterfaceQueryLocalInterface instanceof an6 ? (an6) iInterfaceQueryLocalInterface : new k6g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (k6gVar != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        k6g k6gVar2 = (k6g) k6gVar;
                        Parcel parcelK = k6gVar2.k(k6gVar2.G0(), 2);
                        Account account3 = (Account) e2g.a(parcelK, Account.CREATOR);
                        parcelK.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.X = iBinder;
            account2 = account;
        }
        this.w0 = account2;
        this.Y = scopeArr2;
        this.Z = bundle2;
        this.x0 = ib5VarArr4;
        this.y0 = ib5VarArr3;
        this.z0 = z;
        this.A0 = i4;
        this.B0 = z2;
        this.C0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        o1g.a(this, parcel, i);
    }
}
