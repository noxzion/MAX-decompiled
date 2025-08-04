package defpackage;

/* loaded from: classes.dex */
public final class v23 extends b97 implements u16 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v23(int i) {
        super(1);
        this.a = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        ((Number) obj).intValue();
        throw new IndexOutOfBoundsException(hr1.h(new StringBuilder("Collection doesn't contain element at index "), this.a, '.'));
    }
}
