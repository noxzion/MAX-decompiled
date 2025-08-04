package defpackage;

import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class mxf extends b97 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k7c b;
    public final /* synthetic */ k7c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mxf(k7c k7cVar, k7c k7cVar2, int i) {
        super(1);
        this.a = i;
        this.b = k7cVar;
        this.c = k7cVar2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                aod aodVar = (aod) obj;
                k7c k7cVar = this.b;
                long j = k7cVar.a;
                BigInteger bigInteger = aodVar.h;
                k7cVar.a = j + (bigInteger != null ? bigInteger.longValue() : 0L);
                k7c k7cVar2 = this.c;
                long j2 = k7cVar2.a;
                BigInteger bigInteger2 = aodVar.i;
                k7cVar2.a = j2 + (bigInteger2 != null ? bigInteger2.longValue() : 0L);
                break;
            default:
                bod bodVar = (bod) obj;
                k7c k7cVar3 = this.b;
                long j3 = k7cVar3.a;
                BigInteger bigInteger3 = bodVar.h;
                k7cVar3.a = j3 + (bigInteger3 != null ? bigInteger3.longValue() : 0L);
                k7c k7cVar4 = this.c;
                long j4 = k7cVar4.a;
                BigInteger bigInteger4 = bodVar.i;
                k7cVar4.a = j4 + (bigInteger4 != null ? bigInteger4.longValue() : 0L);
                break;
        }
        return jue.a;
    }
}
