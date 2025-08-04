package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tk3 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk3(Object obj, Continuation continuation, String str) {
        super(2, continuation);
        this.X = obj;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tk3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tk3(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        boa boaVar = (boa) this.X;
        long j = boaVar.a;
        List listK0 = x87.k0(boaVar);
        String str = boaVar.g;
        return new lk3(j, boaVar.b, null, listK0, null, this.Y, str != null ? Uri.parse(str) : null, false, false, boaVar.a(), false, boaVar, 0, false, 29696);
    }
}
