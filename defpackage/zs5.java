package defpackage;

import kotlin.coroutines.Continuation;
import one.me.folders.pickerfolders.FoldersPickerScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class zs5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FoldersPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs5(Continuation continuation, FoldersPickerScreen foldersPickerScreen) {
        super(2, continuation);
        this.Y = foldersPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zs5 zs5Var = (zs5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zs5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zs5 zs5Var = new zs5(continuation, this.Y);
        zs5Var.X = obj;
        return zs5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = FoldersPickerScreen.w0;
        FoldersPickerScreen foldersPickerScreen = this.Y;
        foldersPickerScreen.getClass();
        ((OneMeButton) foldersPickerScreen.Y.T0(foldersPickerScreen, FoldersPickerScreen.w0[3])).setEnabled(zBooleanValue);
        return jue.a;
    }
}
