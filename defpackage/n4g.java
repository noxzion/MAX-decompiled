package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class n4g extends BasePendingResult {
    public final /* synthetic */ int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4g(fzf fzfVar, int i) {
        super(fzfVar);
        this.t = i;
        a24.p(fzfVar, "GoogleApiClient must not be null");
        a24.p(v60.a, "Api must not be null");
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ occ Y(Status status) {
        int i = this.t;
        return status;
    }

    public final void c0(ok okVar) {
        switch (this.t) {
            case 0:
                u3g u3gVar = (u3g) okVar;
                p6g p6gVar = (p6g) u3gVar.o();
                e5g e5gVar = new e5g(this, 0);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(p6gVar.e);
                int i = s3g.a;
                parcelObtain.writeStrongBinder(e5gVar);
                GoogleSignInOptions googleSignInOptions = u3gVar.O0;
                if (googleSignInOptions == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    googleSignInOptions.writeToParcel(parcelObtain, 0);
                }
                p6gVar.H0(parcelObtain, HttpStatus.SC_PROCESSING);
                break;
            default:
                u3g u3gVar2 = (u3g) okVar;
                p6g p6gVar2 = (p6g) u3gVar2.o();
                e5g e5gVar2 = new e5g(this, 1);
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(p6gVar2.e);
                int i2 = s3g.a;
                parcelObtain2.writeStrongBinder(e5gVar2);
                GoogleSignInOptions googleSignInOptions2 = u3gVar2.O0;
                if (googleSignInOptions2 == null) {
                    parcelObtain2.writeInt(0);
                } else {
                    parcelObtain2.writeInt(1);
                    googleSignInOptions2.writeToParcel(parcelObtain2, 0);
                }
                p6gVar2.H0(parcelObtain2, 103);
                break;
        }
    }

    public final void d0(Status status) {
        a24.h("Failed result must not be success", !(status.a <= 0));
        b0(Y(status));
    }
}
