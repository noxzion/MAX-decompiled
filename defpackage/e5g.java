package defpackage;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class e5g extends z1g {
    public final /* synthetic */ int d;
    public final /* synthetic */ n4g e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5g(n4g n4gVar, int i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 6);
        this.d = i;
        this.e = n4gVar;
    }

    @Override // defpackage.z1g, defpackage.b6g
    public void g(Status status) {
        switch (this.d) {
            case 0:
                this.e.b0(status);
                break;
            default:
                super.g(status);
                break;
        }
    }

    @Override // defpackage.z1g, defpackage.b6g
    public void n(Status status) {
        switch (this.d) {
            case 1:
                this.e.b0(status);
                break;
            default:
                super.n(status);
                break;
        }
    }
}
