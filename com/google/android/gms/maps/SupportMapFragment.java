package com.google.android.gms.maps;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.a;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import defpackage.a0g;
import defpackage.azf;
import defpackage.fq;
import defpackage.h2g;
import defpackage.izf;
import defpackage.jzf;
import defpackage.ma6;
import defpackage.na6;
import defpackage.s4g;
import defpackage.u1g;
import defpackage.uzf;
import defpackage.v2b;
import defpackage.yha;

/* loaded from: classes.dex */
public class SupportMapFragment extends a {
    public final yha p1 = new yha(this);

    @Override // androidx.fragment.app.a
    public final void A0() {
        yha yhaVar = this.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar != null) {
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                s4gVar.H0(s4gVar.G0(), 7);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } else {
            yhaVar.c(2);
        }
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a
    public final void F0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.W0 = true;
            yha yhaVar = this.p1;
            yhaVar.Z = activity;
            yhaVar.e();
            GoogleMapOptions googleMapOptionsB = GoogleMapOptions.b(activity, attributeSet);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("MapOptions", googleMapOptionsB);
            yhaVar.d(bundle, new azf(yhaVar, activity, bundle2, bundle));
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // androidx.fragment.app.a
    public final void I0() {
        yha yhaVar = this.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar != null) {
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                s4gVar.H0(s4gVar.G0(), 6);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } else {
            yhaVar.c(5);
        }
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a
    public final void L0() {
        this.W0 = true;
        yha yhaVar = this.p1;
        yhaVar.getClass();
        yhaVar.d(null, new a0g(yhaVar, 1));
    }

    @Override // androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        ClassLoader classLoader = SupportMapFragment.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        yha yhaVar = this.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar == null) {
            Bundle bundle2 = (Bundle) yhaVar.b;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                return;
            }
            return;
        }
        try {
            Bundle bundle3 = new Bundle();
            h2g.I(bundle, bundle3);
            s4g s4gVar = (s4g) v2bVar.c;
            Parcel parcelG0 = s4gVar.G0();
            u1g.b(parcelG0, bundle3);
            Parcel parcelR = s4gVar.R(parcelG0, 10);
            if (parcelR.readInt() != 0) {
                bundle3.readFromParcel(parcelR);
            }
            parcelR.recycle();
            h2g.I(bundle3, bundle);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // androidx.fragment.app.a
    public final void N0() {
        this.W0 = true;
        yha yhaVar = this.p1;
        yhaVar.getClass();
        yhaVar.d(null, new a0g(yhaVar, 0));
    }

    @Override // androidx.fragment.app.a
    public final void O0() {
        yha yhaVar = this.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar != null) {
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                s4gVar.H0(s4gVar.G0(), 16);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } else {
            yhaVar.c(4);
        }
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onLowMemory() {
        v2b v2bVar = (v2b) this.p1.a;
        if (v2bVar != null) {
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                s4gVar.H0(s4gVar.G0(), 9);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a
    public final void s0(Bundle bundle) {
        ClassLoader classLoader = SupportMapFragment.class.getClassLoader();
        if (bundle != null && classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a
    public final void u0(Activity activity) {
        this.W0 = true;
        yha yhaVar = this.p1;
        yhaVar.Z = activity;
        yhaVar.e();
    }

    @Override // androidx.fragment.app.a
    public void w0(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            super.w0(bundle);
            yha yhaVar = this.p1;
            yhaVar.getClass();
            yhaVar.d(bundle, new jzf(yhaVar, bundle));
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // androidx.fragment.app.a
    public View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        yha yhaVar = this.p1;
        yhaVar.getClass();
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        yhaVar.d(bundle, new uzf(yhaVar, frameLayout, layoutInflater, viewGroup, bundle));
        if (((v2b) yhaVar.a) == null) {
            ma6 ma6Var = ma6.d;
            Context context = frameLayout.getContext();
            int iB = ma6Var.b(context, na6.a);
            String strC = izf.c(context, iB);
            String strB = izf.b(context, iB);
            LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            frameLayout.addView(linearLayout);
            TextView textView = new TextView(frameLayout.getContext());
            textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            textView.setText(strC);
            linearLayout.addView(textView);
            Intent intentA = ma6Var.a(iB, context, null);
            if (intentA != null) {
                Button button = new Button(context);
                button.setId(R.id.button1);
                button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                button.setText(strB);
                linearLayout.addView(button);
                button.setOnClickListener(new fq(context, 6, intentA));
            }
        }
        frameLayout.setClickable(true);
        return frameLayout;
    }

    @Override // androidx.fragment.app.a
    public final void z0() {
        yha yhaVar = this.p1;
        v2b v2bVar = (v2b) yhaVar.a;
        if (v2bVar != null) {
            try {
                s4g s4gVar = (s4g) v2bVar.c;
                s4gVar.H0(s4gVar.G0(), 8);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } else {
            yhaVar.c(1);
        }
        this.W0 = true;
    }
}
