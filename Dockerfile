FROM node:22-alpine
WORKDIR /app
ENV NODE_ENV=production PORT=8080
COPY package.json ./
COPY packages ./packages
COPY apps/web ./apps/web
EXPOSE 8080
USER node
CMD ["node","apps/web/src/server.mjs"]
