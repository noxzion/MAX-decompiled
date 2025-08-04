package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Collections;
import java.util.List;
import ru.ok.messages.views.widgets.TamAvatarView;

/* loaded from: classes2.dex */
public final class em3 extends f6c {
    public List X = Collections.emptyList();
    public long Y;
    public cm3 Z;
    public final di3 o;

    public em3(di3 di3Var) {
        this.o = di3Var;
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.X.size();
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        return ((av7) this.X.get(i)).c;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        dm3 dm3Var = (dm3) b7cVar;
        av7 av7Var = (av7) this.X.get(i);
        boolean z = av7Var.h;
        ImageView imageView = dm3Var.J0;
        TamAvatarView tamAvatarView = dm3Var.K0;
        em3 em3Var = dm3Var.N0;
        long j = av7Var.b;
        if (z) {
            imageView.setVisibility(4);
            tamAvatarView.setVisibility(0);
            tamAvatarView.a(em3Var.o.i(j, false), false);
            if (av7Var.k) {
                tamAvatarView.setAlpha(1.0f);
            } else {
                tamAvatarView.setAlpha(0.5f);
            }
        } else {
            imageView.setVisibility(0);
            tamAvatarView.setVisibility(8);
            tamAvatarView.a(em3Var.o.i(j, false), false);
        }
        long j2 = em3Var.Y;
        long j3 = av7Var.c;
        View view = dm3Var.L0;
        if (j3 == j2) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
        dm3Var.M0 = av7Var;
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new dm3(this, LayoutInflater.from(viewGroup.getContext()).inflate(zrb.row_contact_location, viewGroup, false));
    }
}
