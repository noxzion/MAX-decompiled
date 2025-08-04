package defpackage;

import android.os.AsyncTask;

/* loaded from: classes.dex */
public final class j37 extends AsyncTask {
    public final /* synthetic */ r37 a;

    public j37(r37 r37Var) {
        this.a = r37Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        while (true) {
            r37 r37Var = this.a;
            m37 m37VarDequeueWork = r37Var.dequeueWork();
            if (m37VarDequeueWork == null) {
                return null;
            }
            r37Var.onHandleWork(m37VarDequeueWork.getIntent());
            m37VarDequeueWork.a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.a.processorFinished();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.a.processorFinished();
    }
}
