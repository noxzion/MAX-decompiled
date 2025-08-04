package ru.ok.messages.views.fragments.base;

import android.os.Bundle;
import defpackage.udd;

/* loaded from: classes2.dex */
public abstract class FrgBaseNonUi extends FrgBase {
    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return null;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public void w0(Bundle bundle) {
        super.w0(bundle);
        udd.q("ru.ok.messages.views.fragments.base.FrgBaseNonUi", "set retained ".concat(getClass().getName()));
        b1();
    }
}
