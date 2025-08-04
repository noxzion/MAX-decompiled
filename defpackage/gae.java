package defpackage;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import kotlin.coroutines.Continuation;
import ru.ok.TamBottomSheetDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;

/* loaded from: classes2.dex */
public final class gae extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ TamBottomSheetDialogFragment Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gae(TamBottomSheetDialogFragment tamBottomSheetDialogFragment, Continuation continuation) {
        super(2, continuation);
        this.Y = tamBottomSheetDialogFragment;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gae gaeVar = (gae) n((wce) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gaeVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gae gaeVar = new gae(this.Y, continuation);
        gaeVar.X = obj;
        return gaeVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Window window;
        wx3.H(obj);
        wce wceVar = (wce) this.X;
        TamBottomSheetDialogFragment tamBottomSheetDialogFragment = this.Y;
        Dialog dialog = tamBottomSheetDialogFragment.A1;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(wceVar.c ? systemUiVisibility & (-17) : systemUiVisibility | 16);
            window.setNavigationBarColor(wceVar.H);
        }
        View view = tamBottomSheetDialogFragment.Y0;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setBackgroundTintList(ColorStateList.valueOf(wceVar.m));
        }
        ((ScheduledSendPickerDialogFragment) tamBottomSheetDialogFragment).z(wceVar);
        return jue.a;
    }
}
