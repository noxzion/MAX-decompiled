package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class isc implements View.OnFocusChangeListener {
    public final /* synthetic */ tsc a;

    public isc(tsc tscVar) {
        this.a = tscVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        tsc tscVar = this.a;
        View.OnFocusChangeListener onFocusChangeListener = tscVar.mOnQueryTextFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(tscVar, z);
        }
    }
}
