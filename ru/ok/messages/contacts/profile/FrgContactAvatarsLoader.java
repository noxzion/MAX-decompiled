package ru.ok.messages.contacts.profile;

import android.os.Bundle;
import defpackage.a1e;
import defpackage.b16;
import defpackage.fj0;
import defpackage.gw2;
import defpackage.gy9;
import defpackage.i26;
import defpackage.j2b;
import defpackage.jh0;
import defpackage.lg7;
import defpackage.o2a;
import defpackage.pk;
import defpackage.rm3;
import defpackage.tf3;
import defpackage.udd;
import defpackage.uj3;
import defpackage.ut;
import defpackage.vl;
import defpackage.wx3;
import defpackage.yj3;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import ru.ok.messages.views.fragments.base.FrgBaseNonUi;

/* loaded from: classes2.dex */
public class FrgContactAvatarsLoader extends FrgBaseNonUi {
    public long F1;
    public uj3 G1;
    public final ArrayList H1 = new ArrayList();
    public int I1;
    public int J1;
    public int K1;
    public long L1;
    public boolean M1;
    public b16 N1;

    @a1e
    public void onEvent(rm3 rm3Var) {
        List list;
        if (this.L1 != rm3Var.a || (list = rm3Var.b) == null) {
            return;
        }
        this.L1 = 0L;
        if (list.isEmpty()) {
            this.I1 = Integer.MAX_VALUE;
            return;
        }
        udd.q("ru.ok.messages.contacts.profile.FrgContactAvatarsLoader", "onEvent = " + rm3Var);
        this.I1 = list.size() + this.I1;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = this.H1;
        linkedHashSet.addAll(arrayList);
        linkedHashSet.addAll(list);
        arrayList.clear();
        arrayList.addAll(linkedHashSet);
        int i = rm3Var.c;
        this.J1 = i;
        b16 b16Var = this.N1;
        if (b16Var != null) {
            ((ActContactAvatars) b16Var).j0(i + this.K1, arrayList);
        }
    }

    public final void s1() {
        int i = this.I1;
        if ((i == 0 || i < this.J1) && this.L1 == 0) {
            udd.q("ru.ok.messages.contacts.profile.FrgContactAvatarsLoader", "loadNext");
            pk pkVar = (pk) ((o2a) vl.b()).getAccessor().c(pk.class);
            gy9 gy9Var = (gy9) pkVar;
            this.L1 = gy9.v(gy9Var, new ut(((j2b) gy9Var.z()).a.n(), this.F1, this.I1));
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBaseNonUi, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        long j = this.Z.getLong("ru.ok.tamtam.extra.CONTACT_ID", -1L);
        this.F1 = j;
        if (j == -1) {
            uj3 uj3Var = ((yj3) this.Z.getParcelable("ru.ok.tamtam.extra.CONTACT_INFO")).a;
            this.G1 = uj3Var;
            if (uj3Var == null) {
                throw new IllegalArgumentException("contact_id or contact's SearchResult must be defined");
            }
            this.F1 = uj3Var.a;
        }
        if (this.M1) {
            return;
        }
        this.M1 = true;
        uj3 uj3Var2 = this.G1;
        ArrayList arrayList = this.H1;
        if (uj3Var2 != null) {
            lg7 lg7VarG = wx3.g(fj0.a, fj0.X, new gw2(16, this));
            if (!lg7VarG.isEmpty()) {
                arrayList.add(new AbstractMap.SimpleEntry(lg7VarG, Long.valueOf(this.G1.Y)));
            }
        } else {
            final tf3 tf3VarI = this.u1.g().i(this.F1, true);
            final int i = 0;
            final int i2 = 1;
            lg7 lg7VarF = wx3.f(new i26() { // from class: a16
                @Override // defpackage.i26
                public final Object invoke(Object obj, Object obj2) {
                    fj0 fj0Var = (fj0) obj;
                    ej0 ej0Var = (ej0) obj2;
                    switch (i) {
                        case 0:
                            return vx3.t(tf3VarI.a.c.c, fj0Var, ej0Var);
                        default:
                            return vx3.t(tf3VarI.a.c.d, fj0Var, ej0Var);
                    }
                }
            }, new i26() { // from class: a16
                @Override // defpackage.i26
                public final Object invoke(Object obj, Object obj2) {
                    fj0 fj0Var = (fj0) obj;
                    ej0 ej0Var = (ej0) obj2;
                    switch (i2) {
                        case 0:
                            return vx3.t(tf3VarI.a.c.c, fj0Var, ej0Var);
                        default:
                            return vx3.t(tf3VarI.a.c.d, fj0Var, ej0Var);
                    }
                }
            });
            if (!lg7VarF.isEmpty()) {
                arrayList.add(new AbstractMap.SimpleEntry(lg7VarF, Long.valueOf(tf3VarI.a.c.e)));
            }
        }
        int size = arrayList.size();
        this.K1 = size;
        b16 b16Var = this.N1;
        if (b16Var != null) {
            ((ActContactAvatars) b16Var).j0(size, arrayList);
        }
        s1();
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (this.L1 == jh0Var.a) {
            this.L1 = 0L;
            s1();
        }
    }
}
