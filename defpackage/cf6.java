package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cf6 extends l5e implements i26 {
    public final /* synthetic */ ef6 X;
    public final /* synthetic */ File Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf6(ef6 ef6Var, File file, Continuation continuation) {
        super(2, continuation);
        this.X = ef6Var;
        this.Y = file;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cf6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cf6(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) this.X.d.getValue();
        hbaVar.i("Дамп памяти закончился");
        hbaVar.b("Если что файл можно будет найти по этому пути: " + this.Y.getAbsolutePath());
        return hbaVar.j();
    }
}
