package com.facebook.imagepipeline.memory;

import defpackage.h0b;
import defpackage.i0b;
import defpackage.il8;
import defpackage.lj4;
import defpackage.ll8;

@lj4
/* loaded from: classes.dex */
public class NativeMemoryChunkPool extends il8 {
    @lj4
    public NativeMemoryChunkPool(ll8 ll8Var, h0b h0bVar, i0b i0bVar) {
        super(ll8Var, h0bVar, i0bVar);
    }

    @Override // defpackage.hi0
    public final Object a(int i) {
        return new NativeMemoryChunk(i);
    }
}
