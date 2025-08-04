package defpackage;

import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes.dex */
public class lo extends u2 {
    public final /* synthetic */ AppCompatTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(AppCompatTextView appCompatTextView) {
        super(1, appCompatTextView);
        this.c = appCompatTextView;
    }

    @Override // defpackage.ko
    public final void C1(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }

    @Override // defpackage.ko
    public final void q1(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }
}
