package ru.ok.tamtam.materialdialogs;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.ade;
import defpackage.db4;
import defpackage.fja;
import defpackage.nte;
import defpackage.r7e;
import defpackage.wce;
import defpackage.yq4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lru/ok/tamtam/materialdialogs/TamDialogSelectItemTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lade;", "material-dialogs_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class TamDialogSelectItemTextView extends AppCompatTextView implements ade {
    public TamDialogSelectItemTextView(Context context, AttributeSet attributeSet) {
        wce wceVarE;
        super(context, attributeSet, 0);
        E(this);
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context2);
        }
        z(wceVarE);
        nte.k.b(this, yq4.b);
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        setTextColor(wceVar.F);
    }
}
