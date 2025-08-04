package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class qc7 extends Service implements nc7 {
    public final it4 a;

    public qc7() {
        it4 it4Var = new it4();
        it4Var.a = new pc7(this);
        it4Var.b = new Handler();
        this.a = it4Var;
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        return (pc7) this.a.a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.a.t(nb7.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.a.t(nb7.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        nb7 nb7Var = nb7.ON_STOP;
        it4 it4Var = this.a;
        it4Var.t(nb7Var);
        it4Var.t(nb7.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        this.a.t(nb7.ON_START);
        super.onStart(intent, i);
    }
}
