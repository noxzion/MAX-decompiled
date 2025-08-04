package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class c3a extends er3 {
    public int A0;
    public Object X;
    public MessageModel Y;
    public MessageModel Z;
    public Object o;
    public MessageModel w0;
    public int x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ d3a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3a(d3a d3aVar, Continuation continuation) {
        super(continuation);
        this.z0 = d3aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.e(null, this);
    }
}
