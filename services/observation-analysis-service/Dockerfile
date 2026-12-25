FROM python:3.11-slim

WORKDIR /app

RUN python -m pip install --no-cache-dir --index-url https://download.pytorch.org/whl/cpu torch
RUN python -m pip install --no-cache-dir fastapi uvicorn "pydantic>=2,<3" pandas scikit-learn

COPY app/ ./app/
COPY models/observation_alert_model.pt ./models/observation_alert_model.pt

EXPOSE 8000

CMD ["python", "-m", "uvicorn", "app.main:app", "--host", "0.0.0.0", "--port", "8000"]