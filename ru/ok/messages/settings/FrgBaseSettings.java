package ru.ok.messages.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c8d;
import defpackage.mif;
import defpackage.oc4;
import defpackage.r5;
import defpackage.yqb;
import defpackage.z5d;
import defpackage.zrb;
import java.util.ArrayList;
import java.util.List;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public abstract class FrgBaseSettings extends FrgBase {
    public List F1;
    public z5d G1;
    public RecyclerView H1;

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void n1(r5 r5Var) {
        this.r1 = false;
        if (!(r5Var instanceof c8d)) {
            throw new IllegalStateException("FrgBaseSettings must be attach to activity that implements SettingsListener");
        }
    }

    public abstract ArrayList s1();

    public abstract String t1();

    public abstract void u1(int i);

    public abstract void v1(int i, Object obj);

    public final void w1() {
        this.F1.clear();
        this.F1.addAll(s1());
        if (this.H1.Z()) {
            this.H1.post(new oc4(25, this));
        } else {
            this.G1.m();
        }
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        mif mifVarI1 = i1();
        if (mifVarI1 != null) {
            mifVarI1.l(t1());
        }
        View viewInflate = layoutInflater.inflate(zrb.frg_settings_base, viewGroup, false);
        viewInflate.setBackgroundColor(this.v1.m);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(yqb.frg_settings__rv_content);
        this.H1 = recyclerView;
        e0();
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        this.F1 = s1();
        z5d z5dVar = new z5d(c0(), this.F1, this);
        this.G1 = z5dVar;
        this.H1.setAdapter(z5dVar);
        return viewInflate;
    }
}
