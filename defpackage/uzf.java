package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class uzf implements h0g {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ LayoutInflater b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ yha e;

    public uzf(yha yhaVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.e = yhaVar;
        this.a = frameLayout;
        this.b = layoutInflater;
        this.c = viewGroup;
        this.d = bundle;
    }

    @Override // defpackage.h0g
    public final int a() {
        return 2;
    }

    @Override // defpackage.h0g
    public final void b() {
        FrameLayout frameLayout = this.a;
        frameLayout.removeAllViews();
        v2b v2bVar = (v2b) this.e.a;
        LayoutInflater layoutInflater = this.b;
        ViewGroup viewGroup = this.c;
        Bundle bundle = this.d;
        v2bVar.getClass();
        try {
            Bundle bundle2 = new Bundle();
            h2g.I(bundle, bundle2);
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                ks9 ks9Var = new ks9(layoutInflater);
                ks9 ks9Var2 = new ks9(viewGroup);
                Parcel parcelG0 = s4gVar.G0();
                u1g.c(parcelG0, ks9Var);
                u1g.c(parcelG0, ks9Var2);
                u1g.b(parcelG0, bundle2);
                Parcel parcelR = s4gVar.R(parcelG0, 4);
                un6 un6VarK0 = ks9.K0(parcelR.readStrongBinder());
                parcelR.recycle();
                StrictMode.setThreadPolicy(threadPolicy);
                h2g.I(bundle2, bundle);
                frameLayout.addView((View) ks9.L0(un6VarK0));
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
