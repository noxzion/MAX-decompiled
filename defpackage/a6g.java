package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes.dex */
public final class a6g implements ServiceConnection {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a6g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.a) {
            case 0:
                f6g f6gVar = (f6g) this.b;
                f6gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                f6gVar.a().post(new n3g(this, iBinder));
                break;
            default:
                r6g r6gVar = (r6g) this.b;
                r6gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r6gVar.a().post(new e6g(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                f6g f6gVar = (f6g) this.b;
                f6gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                f6gVar.a().post(new f5g(1, this));
                break;
            default:
                r6g r6gVar = (r6g) this.b;
                r6gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r6gVar.a().post(new z5g(1, this));
                break;
        }
    }
}
