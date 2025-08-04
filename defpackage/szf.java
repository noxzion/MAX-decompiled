package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class szf extends ms6 {
    public final /* synthetic */ int d = 1;
    public Object e;

    public szf() {
        this.c = null;
        this.a = false;
        this.b = 0;
    }

    @Override // defpackage.ms6
    public final void g(ok okVar, vde vdeVar) {
        switch (this.d) {
            case 0:
                ((n8c) ((bq0) this.e).d).accept(okVar, vdeVar);
                return;
            default:
                this.e = vdeVar;
                t3g t3gVar = (t3g) ((d4g) okVar).o();
                x4g x4gVar = new x4g(this);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
                int i = d2g.a;
                parcelObtain.writeStrongBinder(x4gVar);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    t3gVar.c.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
        }
    }

    public szf(bq0 bq0Var, ib5[] ib5VarArr, boolean z, int i) {
        this.e = bq0Var;
        this.c = ib5VarArr;
        boolean z2 = false;
        if (ib5VarArr != null && z) {
            z2 = true;
        }
        this.a = z2;
        this.b = i;
    }
}
