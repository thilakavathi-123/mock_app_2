# Contributing to DISCARD

Thank you for contributing to **DISCARD** (`com.discard.app`).

## Guidelines
- Keep all Android source code inside `source-code/`.
- Follow MVVM architecture and reuse components from `ui/components/`.
- Only add credible, non-invented disaster safety guidance (e.g., NDMA, NDRF, WHO, Red Cross).
- Do **not** add fake live emergency alerts or request unnecessary runtime permissions.
- Never commit API keys, passwords, keystores, or build outputs.

## Workflow
1. Create a focused change with clear scope.
2. Add or update unit tests in `source-code/app/src/test/`.
3. Commit with a clear conventional commit message (`feat:`, `fix:`, `test:`, `docs:`).
4. Push to `main` (never force-push).
