package defpackage;

import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import one.me.chats.picker.ActChatPickerCompat;

/* loaded from: classes.dex */
public final class t5 extends CoordinatorLayout implements mhe {
    public final /* synthetic */ ActChatPickerCompat P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(ActChatPickerCompat actChatPickerCompat) {
        super(actChatPickerCompat, null);
        this.P0 = actChatPickerCompat;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(pdaVar.b().i);
        km4.d(km4.y0.n(this.P0), this);
    }
}
