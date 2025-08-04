package ru.ok.messages.views.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import defpackage.ade;
import defpackage.aic;
import defpackage.db4;
import defpackage.fja;
import defpackage.j2b;
import defpackage.js;
import defpackage.mn4;
import defpackage.nqc;
import defpackage.o2b;
import defpackage.pc0;
import defpackage.pfa;
import defpackage.sc0;
import defpackage.wce;
import defpackage.y66;
import defpackage.z66;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/views/widgets/TamAvatarView;", "Lsc0;", "", "Lade;", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class TamAvatarView extends sc0 implements ade {
    public wce C0;

    public TamAvatarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        if (!isInEditMode()) {
            setLayerType(2, null);
            y66 y66VarA = new z66(getContext().getResources()).a();
            getContext();
            mn4 mn4Var = new mn4(y66VarA);
            this.a = mn4Var;
            mn4Var.e().setCallback(this);
            nqc nqcVarX = pfa.x(context);
            this.o = nqcVarX.o();
            this.x0 = (pc0) nqcVarX.getAccessor().c(pc0.class);
            this.y0 = ((j2b) nqcVarX.q()).a;
            this.w0 = nqcVarX.f();
            this.z0 = (o2b) nqcVarX.getAccessor().c(o2b.class);
        }
        wce wceVar = (wce) wce.d0.a.getValue();
        this.C0 = wceVar == null ? db4.e0 : wceVar;
        this.C0 = fja.E(context);
    }

    @Override // defpackage.sc0
    public final void c(Drawable drawable) {
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(aic.c);
            if (drawableFindDrawableByLayerId != null) {
                js.D(drawableFindDrawableByLayerId, this.C0.m);
            }
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(aic.b);
            if (drawableFindDrawableByLayerId2 != null) {
                js.D(drawableFindDrawableByLayerId2, this.C0.k);
            }
        }
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        this.C0 = wceVar;
        c(this.b);
    }
}
