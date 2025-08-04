package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class ksc implements View.OnKeyListener {
    public final /* synthetic */ tsc a;

    public ksc(tsc tscVar) {
        this.a = tscVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        tsc tscVar = this.a;
        if (tscVar.mSearchable == null) {
            return false;
        }
        if (tscVar.mSearchSrcTextView.isPopupShowing() && tscVar.mSearchSrcTextView.getListSelection() != -1) {
            return tscVar.onSuggestionsKey(view, i, keyEvent);
        }
        if (TextUtils.getTrimmedLength(tscVar.mSearchSrcTextView.getText()) == 0 || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
            return false;
        }
        view.cancelLongPress();
        tscVar.launchQuerySearch(0, null, tscVar.mSearchSrcTextView.getText().toString());
        return true;
    }
}
