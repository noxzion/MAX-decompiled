package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class od0 extends l5e implements i26 {
    public final /* synthetic */ pd0 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ d0f Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od0(pd0 pd0Var, Context context, d0f d0fVar, Continuation continuation) {
        super(2, continuation);
        this.X = pd0Var;
        this.Y = context;
        this.Z = d0fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((od0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new od0(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        pd0 pd0Var = this.X;
        Context context = this.Y;
        d0f d0fVar = this.Z;
        try {
            InputStream inputStreamOpen = context.getAssets().open(d0fVar.a);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return pd0.a(pd0Var, bArr, d0fVar);
        } catch (IOException e) {
            udd.q("BackgroundDataLoader", "load assets failed: " + e);
            return null;
        }
    }
}
