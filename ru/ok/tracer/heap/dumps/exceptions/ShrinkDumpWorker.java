package ru.ok.tracer.heap.dumps.exceptions;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.gf6;
import defpackage.gh7;
import defpackage.n1g;
import defpackage.oyb;
import defpackage.pk6;
import defpackage.urd;
import defpackage.x3a;
import defpackage.xhd;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/ok/tracer/heap/dumps/exceptions/ShrinkDumpWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "tracer-heap-dumps_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes2.dex */
public final class ShrinkDumpWorker extends Worker {
    public ShrinkDumpWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final gh7 b() {
        String strE = getInputData().e("param_dump_path");
        if (strE == null || strE.length() == 0) {
            return gh7.a();
        }
        String strE2 = getInputData().e("param_tag");
        File file = new File(strE);
        long length = file.length();
        if (length < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            file.delete();
            return gh7.b();
        }
        x3a x3aVar = n1g.c;
        if (xhd.h(x3aVar)) {
            file.delete();
            return gh7.b();
        }
        try {
            File fileJ = gf6.j(getApplicationContext(), x3aVar);
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                int i = pk6.A0;
                pk6 pk6Var = new pk6(new DataInputStream(new BufferedInputStream(bufferedInputStream)));
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileJ));
                    try {
                        oyb.p(pk6Var, bufferedOutputStream, 8192);
                        urd.l(bufferedOutputStream, null);
                        urd.l(pk6Var, null);
                        file.delete();
                        xhd.l(getApplicationContext(), x3aVar, fileJ, strE2, Long.valueOf(length), null, 200);
                        return gh7.b();
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                file.delete();
                throw th;
            }
        } catch (IOException unused) {
            return gh7.a();
        }
    }
}
