package ru.ok.messages.location;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.hne;
import ru.ok.messages.location.view.SupportMapFragmentImpl;

/* loaded from: classes2.dex */
public class TamSupportMapFragment extends SupportMapFragmentImpl {
    public FrameLayout q1;
    public hne r1;

    @Override // androidx.fragment.app.a
    public final View l0() {
        return this.q1;
    }

    @Override // com.google.android.gms.maps.SupportMapFragment, androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.q1 = (FrameLayout) super.y0(layoutInflater, viewGroup, bundle);
        hne hneVar = new hne(c0());
        this.r1 = hneVar;
        hneVar.addView(this.q1);
        return this.r1;
    }
}
