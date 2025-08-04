package defpackage;

import androidx.work.WorkRequest;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class muf extends b97 implements s16 {
    public final /* synthetic */ WorkRequest a;
    public final /* synthetic */ itf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ otf o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public muf(WorkRequest workRequest, itf itfVar, String str, otf otfVar) {
        super(0);
        this.a = workRequest;
        this.b = itfVar;
        this.c = str;
        this.o = otfVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        List listSingletonList = Collections.singletonList(this.a);
        new bz4(new wsf(this.b, this.c, a35.b, listSingletonList), this.o).run();
        return jue.a;
    }
}
